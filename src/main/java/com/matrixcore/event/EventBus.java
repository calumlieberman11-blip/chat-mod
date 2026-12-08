package com.matrixcore.event;

import java.lang.reflect.Method;
import java.util.*;

public class EventBus {
    private final Map<Class<?>, List<Subscriber>> listeners = new HashMap<>();

    public void register(Object obj) {
        Class<?> clazz = obj.getClass();
        for (Method method : clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(Subscribe.class)) {
                Class<?>[] params = method.getParameterTypes();
                if (params.length == 1) {
                    Class<?> eventType = params[0];
                    listeners.computeIfAbsent(eventType, k -> new ArrayList<>())
                            .add(new Subscriber(obj, method));
                }
            }
        }
    }

    public void unregister(Object obj) {
        listeners.values().forEach(list -> list.removeIf(s -> s.object == obj));
    }

    public void post(Event event) {
        List<Subscriber> subs = listeners.get(event.getClass());
        if (subs != null) {
            for (Subscriber sub : subs) {
                try {
                    sub.method.invoke(sub.object, event);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private static class Subscriber {
        final Object object;
        final Method method;
        Subscriber(Object object, Method method) {
            this.object = object;
            this.method = method;
        }
    }
}