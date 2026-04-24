package com.adoption.pet_adoption.states;

import com.adoption.pet_adoption.context.Pet;
import com.adoption.pet_adoption.state.PetState;

public class AvailableState implements PetState {

    @Override
    public void startEvaluation(Pet pet) {
        pet.setState(new UnderEvaluationState());
    }

    @Override
    public void approveEvaluation(Pet pet) {
        System.out.println("La mascota debe iniciar evaluación primero.");
    }

    @Override
    public void rejectEvaluation(Pet pet) {
        System.out.println("La mascota debe iniciar evaluación primero.");
    }

    @Override
    public void confirmAdoption(Pet pet) {
        System.out.println("La mascota no está en período de prueba.");
    }

    @Override
    public void returnPet(Pet pet) {
        System.out.println("La mascota ya está disponible.");
    }

    @Override
    public void reintegrate(Pet pet) {
        System.out.println("La mascota ya está disponible.");
    }

    @Override
    public String getStateName() { return "DISPONIBLE"; }
}
