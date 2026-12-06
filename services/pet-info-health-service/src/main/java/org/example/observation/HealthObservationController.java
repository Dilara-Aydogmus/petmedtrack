package org.example.observation;
import jakarta.validation.Valid;
import org.example.observation.dto.CreateHealthObservationRequest;
import org.example.observation.dto.HealthObservationResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/pets/{petId}/observations")
public class HealthObservationController {
    private final HealthObservationService observationService;

    public HealthObservationController(HealthObservationService observationService){
        this.observationService = observationService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
        public HealthObservationResponse create(@PathVariable Long petId, @Valid @RequestBody CreateHealthObservationRequest request){
            HealthObservation observation = observationService.create(petId, request);
            return toResponse(observation);
        }

        @GetMapping
    public List<HealthObservationResponse> getForPet(@PathVariable Long petId){
        List<HealthObservation> observations = observationService.findForPet(petId);
        List<HealthObservationResponse> responses = new ArrayList<>();

        for(HealthObservation observation : observations){
            HealthObservationResponse response = toResponse(observation);
            responses.add(response);
        }
        return responses;
    }

    private HealthObservationResponse toResponse(HealthObservation observation){
        return new HealthObservationResponse(observation.getId(),
                                            observation.getPet().getId(),
                                            observation.getNote(),
                                            observation.getRecordedAt()
        );
    }
}

