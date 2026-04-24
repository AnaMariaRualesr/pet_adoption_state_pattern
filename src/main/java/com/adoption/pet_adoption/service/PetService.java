package com.adoption.pet_adoption.service;

import com.adoption.pet_adoption.context.Pet;
import com.adoption.pet_adoption.dto.PetDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PetService {

    private final List<Pet> pets = new ArrayList<>();

    public PetDTO registerPet(PetDTO dto) {
        Pet pet = new Pet(
            UUID.randomUUID().toString().substring(0, 8).toUpperCase(),
            dto.getName(),
            dto.getSpecies(),
            dto.getBreed(),
            dto.getAge()
        );
        pets.add(pet);
        return toDTO(pet);
    }

    public List<PetDTO> getAllPets() {
        return pets.stream().map(this::toDTO).collect(Collectors.toList());
    }

    public Optional<PetDTO> startEvaluation(String id) {
        return findById(id).map(pet -> {
            pet.startEvaluation();
            return toDTO(pet);
        });
    }

    public Optional<PetDTO> approveEvaluation(String id) {
        return findById(id).map(pet -> {
            pet.approveEvaluation();
            return toDTO(pet);
        });
    }

    public Optional<PetDTO> rejectEvaluation(String id) {
        return findById(id).map(pet -> {
            pet.rejectEvaluation();
            return toDTO(pet);
        });
    }

    public Optional<PetDTO> confirmAdoption(String id) {
        return findById(id).map(pet -> {
            pet.confirmAdoption();
            return toDTO(pet);
        });
    }

    public Optional<PetDTO> returnPet(String id) {
        return findById(id).map(pet -> {
            pet.returnPet();
            return toDTO(pet);
        });
    }

    public Optional<PetDTO> reintegrate(String id) {
        return findById(id).map(pet -> {
            pet.reintegrate();
            return toDTO(pet);
        });
    }

    public void clearAllPets() {
        pets.clear();
    }

    private Optional<Pet> findById(String id) {
        return pets.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    private PetDTO toDTO(Pet pet) {
        return new PetDTO(
            pet.getId(),
            pet.getName(),
            pet.getSpecies(),
            pet.getBreed(),
            pet.getAge(),
            pet.getCurrentStateName()
        );
    }
}