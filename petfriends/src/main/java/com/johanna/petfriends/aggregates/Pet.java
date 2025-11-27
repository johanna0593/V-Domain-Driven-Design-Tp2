package com.johanna.petfriends.aggregates;


import com.johanna.petfriends.events.DomainEventPublisher;
import com.johanna.petfriends.events.PetVacinadoEvent;

public class Pet {
    private String id;
    private String nome;
    private String ownerId;

    public Pet(String id, String nome, String ownerId) {
        this.id = id;
        this.nome = nome;
        this.ownerId = ownerId;
    }

    // Getters
    public String getId() { return id; }
    public String getNome() { return nome; }
    public String getOwnerId() { return ownerId; }

    // Método de negócio: vacinar o pet e publicar evento
    public void vacinar(String vacina) {
        // 1) Regras de negócio simples (invariante)
        if (vacina == null || vacina.isBlank()) {
            throw new IllegalArgumentException("Vacina inválida");
        }

        // Aqui você poderia registrar a vacinação no estado interno (lista, DB, etc.)
        System.out.println("Registrando vacinação para pet " + id + " com vacina: " + vacina);

        // 2) Publicar evento de domínio para comunicar a mudança
        PetVacinadoEvent event = new PetVacinadoEvent(this.id, vacina);
        DomainEventPublisher.publish(event);
    }

    public void mostrarInfo() {
        System.out.println("Pet: " + nome + ", ID: " + id + ", OwnerID: " + ownerId);
    }
}