package net.vulcandev.vulcanapi.event;

import lombok.AllArgsConstructor;
import net.vulcandev.vulcanapi.VulcanAPI;
import net.xantharddev.vulcanlib.Logger;
import org.jetbrains.annotations.ApiStatus;

import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ConcurrentHashMap;

public class VulcanEventManager {

    private final Map<Class<? extends VulcanEvent>, List<RegisteredListener>> listeners = new ConcurrentHashMap<>();

    private VulcanEventManager() {}

    private static final class InstanceHolder {
        static final VulcanEventManager instance = new VulcanEventManager();
    }

    public static VulcanEventManager getInstance() {
        return InstanceHolder.instance;
    }

    private void log(String message) {
        VulcanAPI plugin = VulcanAPI.getInstance();
        if (plugin != null) Logger.log(plugin, message);
    }

    public void registerListener(VulcanListener listener) {
        Class<?> clazz = listener.getClass();

        for (Method method : clazz.getDeclaredMethods()) {
            EventHandler annotation = method.getAnnotation(EventHandler.class);
            if (annotation == null) continue;

            Class<?>[] params = method.getParameterTypes();
            if (params.length != 1 || !VulcanEvent.class.isAssignableFrom(params[0])) {
                log("Invalid event handler: " + method.getName() + " in " + clazz.getSimpleName());
                continue;
            }

            @SuppressWarnings("unchecked")
            Class<? extends VulcanEvent> eventType = (Class<? extends VulcanEvent>) params[0];

            method.setAccessible(true);
            RegisteredListener regListener = new RegisteredListener(
                    listener, clazz.getClassLoader(), method, annotation.priority(), annotation.ignoreCancelled()
            );

            listeners.computeIfAbsent(eventType, k -> new CopyOnWriteArrayList<>()).add(regListener);

            listeners.get(eventType).sort(Comparator.comparingInt(a -> a.priority.getPriority()));
        }

        log("Registered listener: " + clazz.getSimpleName());
    }

    public void unregisterListener(VulcanListener listener) {
        listeners.values().forEach(list ->
                list.removeIf(registered -> registered.listener == listener));

        log("Unregistered listener: " + listener.getClass().getSimpleName());
    }

    // A plugin that disables without unregistering would keep its handlers called and its classes alive.
    @ApiStatus.Internal
    public void unregisterLoadedBy(ClassLoader loader) {
        int[] removed = {0};
        listeners.values().forEach(list -> list.removeIf(registered -> {
            boolean owned = registered.loader == loader;
            if (owned) removed[0]++;
            return owned;
        }));
        if (removed[0] > 0) log("Released " + removed[0] + " event handler(s) of a disabled plugin");
    }

    public boolean callEvent(VulcanEvent event) {
        List<RegisteredListener> eventListeners = listeners.get(event.getClass());
        if (eventListeners == null) {
            return event instanceof Cancellable && ((Cancellable) event).isCancelled();
        }

        for (RegisteredListener listener : eventListeners) {
            if (event instanceof Cancellable && ((Cancellable) event).isCancelled()
                    && listener.ignoreCancelled) {
                continue;
            }

            try {
                listener.method.invoke(listener.listener, event);
            } catch (Exception e) {
                log("Error executing event handler: " + e.getMessage());
                e.printStackTrace();
            }
        }

        return event instanceof Cancellable && ((Cancellable) event).isCancelled();
    }

    @ApiStatus.Internal
    public void shutdown() {
        listeners.clear();
        log("Event manager shutdown - all listeners cleared");
    }

    public int getListenerCount(Class<? extends VulcanEvent> eventClass) {
        List<RegisteredListener> list = listeners.get(eventClass);
        return list == null ? 0 : list.size();
    }

    public int getTotalListenerCount() {
        return listeners.values().stream()
                .mapToInt(List::size)
                .sum();
    }

    @AllArgsConstructor
    private static class RegisteredListener {
        final VulcanListener listener;
        final ClassLoader loader;
        final Method method;
        final EventPriority priority;
        final boolean ignoreCancelled;
    }
}
