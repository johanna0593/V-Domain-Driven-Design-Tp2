package com.johanna.petfriends.events;


public class PetVacinadoEvent extends DomainEvent {
    private final String petId;
    private final String vacina;

    public PetVacinadoEvent(String petId, String vacina) {
        super();
        this.petId = petId;
        this.vacina = vacina;
    }

    public String getPetId() {
        return petId;
    }

    public String getVacina() {
        return vacina;
    }

    @Override
    public String toString() {
        return "PetVacinadoEvent{petId='" + petId + "', vacina='" + vacina + "', occurredOn=" + getOccurredOn() + "}";
    }
}