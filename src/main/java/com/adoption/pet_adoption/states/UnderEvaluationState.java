package com.adoption.pet_adoption.states;

import com.adoption.pet_adoption.context.Pet;
import com.adoption.pet_adoption.state.PetState;

public class UnderEvaluationState implements PetState {

    @Override
    public void startEvaluation(Pet pet) {
        System.out.println("La mascota ya está en evaluación.");
    }

    @Override
    public void approveEvaluation(Pet pet) {
        pet.setState(new TrialPeriodState());
    }

    @Override
    public void rejectEvaluation(Pet pet) {
        pet.setState(new RejectedState());
    }

    @Override
    public void confirmAdoption(Pet pet) {
        System.out.println("Debe completar el período de prueba primero.");
    }

    @Override
    public void returnPet(Pet pet) {
        System.out.println("La mascota está en evaluación, no en adopción.");
    }

    @Override
    public void reintegrate(Pet pet) {
        System.out.println("La mascota está en evaluación, no rechazada.");
    }

    @Override
    public String getStateName() { return "EN_EVALUACION"; }
}