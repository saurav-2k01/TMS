package com.masti.commons.events;

import com.vaadin.flow.spring.annotation.UIScope;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

@Component
@Scope(WebApplicationContext.SCOPE_APPLICATION)
public class EventBus {

    private final Map<Class<?>, List<Consumer<?>>> listeners = new ConcurrentHashMap<>();

    public <T> void register(Class<T> eventType, Consumer<T> listener) {
        listeners
                .computeIfAbsent(eventType, e -> new CopyOnWriteArrayList<>())
                .add(listener);
    }

    @SuppressWarnings("unchecked")
    public <T> void fire(T payload) {
        Class<?> eventType = payload.getClass();
        List<Consumer<?>> handlers = listeners.get(eventType);

        if (handlers != null) {
            for (Consumer<?> handler : handlers) {
                ((Consumer<T>) handler).accept(payload);
            }
        }
    }
}

