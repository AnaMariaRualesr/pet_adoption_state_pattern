package com.adoption.pet_adoption.state;

import com.adoption.pet_adoption.context.Pet;

public interface PetState {
    void startEvaluation(Pet pet);
    void approveEvaluation(Pet pet);
    void rejectEvaluation(Pet pet);
    void confirmAdoption(Pet pet);
    void returnPet(Pet pet);
    void reintegrate(Pet pet);
    String getStateName();
}