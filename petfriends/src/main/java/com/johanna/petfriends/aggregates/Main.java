package com.johanna.petfriends.aggregates;

import com.johanna.petfriends.events.DomainEvent;
import com.johanna.petfriends.events.DomainEventPublisher;
import com.johanna.petfriends.events.PetVacinadoEvent;

public class Main {
    public static void main(String[] args) {

        // Registrar um listener simples que imprime qualquer evento recebido
        DomainEventPublisher.subscribe(event -> {
            if (event instanceof PetVacinadoEvent) {
                PetVacinadoEvent e = (PetVacinadoEvent) event;
                System.out.println("Listener: Recebi evento de vacinação -> petId="
                        + e.getPetId() + ", vacina=" + e.getVacina());
            } else {
                System.out.println("Listener: Recebi evento genérico: " + event);
            }
        });

        // Criar um pet
        Pet pet = new Pet("pet001", "Rex", "owner123");
        pet.mostrarInfo();

        // Executar o método de negócio que publica o evento
        pet.vacinar("V8");

        System.out.println("Fim do teste.");
    }
}

