package org.example.auth;

import org.example.clinic.Clinic;
import org.example.common.ResourceNotFoundException;
import org.example.veterinarian.Veterinarian;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.example.owner.Owner;

@Service
public class CurrentUserService {
    private final AuthService authService;

    public CurrentUserService(AuthService authService) {
        this.authService = authService;
    }

    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();
        User user = authService.findByUsername(username);
        if (user == null) {
            throw new ResourceNotFoundException("Current user not found");
        }
        return user;
    }

    public Clinic getCurrentClinic() {
        User user = getCurrentUser();
        Clinic clinic = user.getClinic();
        if (clinic == null) {
            throw new IllegalArgumentException("User is not connected to a clinic");
        }
        return clinic;
    }


    public Long getCurrentClinicId() {
        Clinic clinic = getCurrentClinic();
        return clinic.getId();
    }

    public Owner getCurrentOwner() {
        User currentUser = getCurrentUser();
        if (currentUser instanceof Owner){
            Owner currentOwner = (Owner) currentUser;
            return currentOwner;
        }
        throw new IllegalArgumentException("Giriş yapan hesap Owner değil");
    }
}