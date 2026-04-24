package com.adoption.pet_adoption.states;

import com.adoption.pet_adoption.context.Pet;
import com.adoption.pet_adoption.state.PetState;

public class TrialPeriodState implements PetState {

    @Override
    public void startEvaluation(Pet pet) {
        System.out.println("La mascota ya superó la evaluación.");
    }

    @Override
    public void approveEvaluation(Pet pet) {
        System.out.println("La evaluación ya fue aprobada.");
    }

    @Override
    public void rejectEvaluation(Pet pet) {
        System.out.println("La evaluación ya fue aprobada.");
    }

    @Override
    public void confirmAdoption(Pet pet) {
        pet.setState(new AdoptedState());
    }

    @Override
    public void returnPet(Pet pet) {
        pet.setState(new AvailableState());
    }

    @Override
    public void reintegrate(Pet pet) {
        System.out.println("La mascota no está rechazada.");
    }

    @Override
    public String getStateName() { return "EN_PERIODO_DE_PRUEBA"; }
}