package com.adoption.pet_adoption.context;

import com.adoption.pet_adoption.state.PetState;
import com.adoption.pet_adoption.states.AvailableState;

public class Pet {

    private String id;
    private String name;
    private String species;
    private String breed;
    private int age;
    private PetState currentState;

    public Pet(String id, String name, String species, String breed, int age) {
        this.id = id;
        this.name = name;
        this.species = species;
        this.breed = breed;
        this.age = age;
        this.currentState = new AvailableState();
    }

    public void setState(PetState state) { this.currentState = state; }
    public PetState getCurrentState() { return currentState; }
    public String getCurrentStateName() { return currentState.getStateName(); }

    public void startEvaluation() { currentState.startEvaluation(this); }
    public void approveEvaluation() { currentState.approveEvaluation(this); }
    public void rejectEvaluation() { currentState.rejectEvaluation(this); }
    public void confirmAdoption() { currentState.confirmAdoption(this); }
    public void returnPet() { currentState.returnPet(this); }
    public void reintegrate() { currentState.reintegrate(this); }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getSpecies() { return species; }
    public String getBreed() { return breed; }
    public int getAge() { return age; }
}