package com.johanna.petfriends.events;


import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class DomainEventPublisher {
    // Lista simples de listeners; em produção você usaria um bus (Kafka, Rabbit, etc.)
    private static final List<Consumer<DomainEvent>> listeners = new ArrayList<>();

    public static void subscribe(Consumer<DomainEvent> listener) {
        listeners.add(listener);
    }

    public static void publish(DomainEvent event) {
        // publica para todos os listeners registrados
        for (Consumer<DomainEvent> listener : listeners) {
            try {
                listener.accept(event);
            } catch (Exception e) {
                System.err.println("Erro ao notificar listener: " + e.getMessage());
            }
        }
    }
}