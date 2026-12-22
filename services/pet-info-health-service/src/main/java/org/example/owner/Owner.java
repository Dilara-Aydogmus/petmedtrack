package org.example.owner;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

import org.example.auth.User;
import org.example.clinic.Clinic;

@Entity
@Table(name = "owners")
@DiscriminatorValue("OWNER")
@Getter
@Setter
@NoArgsConstructor
public class Owner extends User {

    @Column(nullable = false)
    private boolean active = true;

    public Owner(
            String username,
            String password,
            String firstName,
            String lastName,
            String email,
            String phoneNumber,
            Clinic clinic
    ) {
        super(username, password, firstName, lastName, email, phoneNumber, clinic);
    }

}

