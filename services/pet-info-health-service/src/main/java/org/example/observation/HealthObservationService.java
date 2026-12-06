package org.example.observation;

import org.example.observation.dto.CreateHealthObservationRequest;
import org.example.pet.Pet;
import org.example.pet.PetService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HealthObservationService {
    private final HealthObservationRepository observationRepository;
    private final PetService petService;

    public HealthObservationService(HealthObservationRepository observationRepository, PetService petService) {
        this.observationRepository = observationRepository;
        this.petService = petService;
    }

    public HealthObservation create(Long petId, CreateHealthObservationRequest request) {
        Pet pet = petService.findById(petId);
        HealthObservation observation = new HealthObservation(pet, request.getNote().trim());
        return observationRepository.save(observation);
    }

    public List<HealthObservation> findForPet(Long petId){
        petService.findById(petId);
        return observationRepository.findByPetIdOrderByRecordedAtDesc(petId);
    }

}