package com.adoption.pet_adoption.states;

import com.adoption.pet_adoption.context.Pet;
import com.adoption.pet_adoption.state.PetState;

public class AdoptedState implements PetState {

    @Override
    public void startEvaluation(Pet pet) {
        System.out.println("La mascota ya fue adoptada.");
    }

    @Override
    public void approveEvaluation(Pet pet) {
        System.out.println("La mascota ya fue adoptada.");
    }

    @Override
    public void rejectEvaluation(Pet pet) {
        System.out.println("La mascota ya fue adoptada.");
    }

    @Override
    public void confirmAdoption(Pet pet) {
        System.out.println("La mascota ya fue adoptada.");
    }

    @Override
    public void returnPet(Pet pet) {
        System.out.println("La mascota ya fue adoptada.");
    }

    @Override
    public void reintegrate(Pet pet) {
        System.out.println("La mascota ya fue adoptada.");
    }

    @Override
    public String getStateName() { return "ADOPTADO"; }
}