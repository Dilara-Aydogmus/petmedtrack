package org.example.observation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HealthObservationRepository extends JpaRepository<HealthObservation, Long> {
    List<HealthObservation> findByPetIdOrderByRecordedAtDesc(Long petId);
}
