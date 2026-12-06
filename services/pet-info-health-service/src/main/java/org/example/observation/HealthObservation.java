package org.example.observation;
import jakarta.persistence.*;
import org.example.pet.Pet;
import java.time.LocalDateTime;

@Entity
@Table(name = "health_observations")
public class HealthObservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pet_id", nullable = false)
    private Pet pet;

    @Column(nullable = false, length = 2000)
    private String note;

    @Column(nullable = false)
    private LocalDateTime recordedAt;

    protected HealthObservation(){
    }

    public HealthObservation(Pet pet, String note){
        this.pet = pet;
        this.note = note;
        this.recordedAt = LocalDateTime.now();
    }

    public Long getId(){
        return id;
    }

    public Pet getPet(){
        return pet;
    }

    public String getNote(){
        return note;
    }

    public LocalDateTime getRecordedAt(){
        return recordedAt;
    }

    public void assignRiskLevel(ObservationRiskLevel riskLevel){
        this.riskLevel = riskLevel;
    }

    public ObservationRiskLevel getRiskLevel(){
        return riskLevel;
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "risk_level")
    private ObservationRiskLevel riskLevel;
}
