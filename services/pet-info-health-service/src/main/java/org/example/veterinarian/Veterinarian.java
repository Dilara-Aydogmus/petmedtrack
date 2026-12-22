package org.example.veterinarian;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.auth.User;
import org.example.clinic.Clinic;

import java.time.LocalDateTime;

@Entity
@Table(name = "veterinarians")
@DiscriminatorValue("VET")
@Getter
@Setter
@NoArgsConstructor
public class Veterinarian extends User {

    public Veterinarian(String username, String password, String firstName, String lastName, String email, String phoneNumber, Clinic clinic){
        super(username, password, firstName, lastName, email, phoneNumber, clinic);
    }
}
