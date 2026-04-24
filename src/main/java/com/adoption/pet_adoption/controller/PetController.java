package com.adoption.pet_adoption.controller;

import com.adoption.pet_adoption.dto.PetDTO;
import com.adoption.pet_adoption.service.PetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @PostMapping
    public ResponseEntity<PetDTO> registerPet(@RequestBody PetDTO dto) {
        return ResponseEntity.ok(petService.registerPet(dto));
    }

    @GetMapping
    public ResponseEntity<List<PetDTO>> getAllPets() {
        return ResponseEntity.ok(petService.getAllPets());
    }

    @PutMapping("/{id}/start-evaluation")
    public ResponseEntity<PetDTO> startEvaluation(@PathVariable String id) {
        return petService.startEvaluation(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/approve-evaluation")
    public ResponseEntity<PetDTO> approveEvaluation(@PathVariable String id) {
        return petService.approveEvaluation(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/reject-evaluation")
    public ResponseEntity<PetDTO> rejectEvaluation(@PathVariable String id) {
        return petService.rejectEvaluation(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/confirm-adoption")
    public ResponseEntity<PetDTO> confirmAdoption(@PathVariable String id) {
        return petService.confirmAdoption(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/return-pet")
    public ResponseEntity<PetDTO> returnPet(@PathVariable String id) {
        return petService.returnPet(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/reintegrate")
    public ResponseEntity<PetDTO> reintegrate(@PathVariable String id) {
        return petService.reintegrate(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping
    public ResponseEntity<Void> clearAllPets() {
        petService.clearAllPets();
        return ResponseEntity.ok().build();
    }
}