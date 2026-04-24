package com.adoption.pet_adoption.states;

import com.adoption.pet_adoption.context.Pet;
import com.adoption.pet_adoption.state.PetState;

public class RejectedState implements PetState {

    @Override
    public void startEvaluation(Pet pet) {
        System.out.println("La mascota fue rechazada. Debe reintegrarse primero.");
    }

    @Override
    public void approveEvaluation(Pet pet) {
        System.out.println("La mascota fue rechazada.");
    }

    @Override
    public void rejectEvaluation(Pet pet) {
        System.out.println("La mascota ya fue rechazada.");
    }

    @Override
    public void confirmAdoption(Pet pet) {
        System.out.println("La mascota fue rechazada. Debe reintegrarse primero.");
    }

    @Override
    public void returnPet(Pet pet) {
        System.out.println("La mascota ya está rechazada.");
    }

    @Override
    public void reintegrate(Pet pet) {
        pet.setState(new AvailableState());
    }

    @Override
    public String getStateName() { return "RECHAZADO"; }
}
