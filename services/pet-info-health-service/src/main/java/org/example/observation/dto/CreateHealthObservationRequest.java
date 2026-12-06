package org.example.observation.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreateHealthObservationRequest {
    @NotBlank(message = "Observation note is required")
    @Size(max = 2000, message = "Observation note must be at most 2000 characters")
    private String note;
}
