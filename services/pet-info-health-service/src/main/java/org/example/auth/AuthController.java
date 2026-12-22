package org.example.auth;
import jakarta.validation.Valid;
import org.example.auth.dto.CreateUserRequest;
import org.example.auth.dto.LoginRequest;
import org.example.auth.dto.UserResponse;
import org.example.security.JwtService;
import org.example.veterinarian.Veterinarian;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.example.auth.dto.CurrentUserResponse;
import org.example.clinic.Clinic;
import org.example.clinic.ClinicService;
import org.example.owner.Owner;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;
    private final ClinicService clinicService;
    private final CurrentUserService currentUserService;

    public AuthController(AuthService authService, JwtService jwtService,
                          ClinicService clinicService,
                          CurrentUserService currentUserService) {
        this.authService = authService;
        this.jwtService = jwtService;
        this.clinicService = clinicService;
        this.currentUserService = currentUserService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@Valid @RequestBody CreateUserRequest request) {
        String role = request.getRole().trim().toUpperCase();

        if (!role.equals("USER") && !role.equals("VET")) {
            throw new IllegalArgumentException("Role must be USER or VET");
        }

        Clinic clinic;
        User account;

        if (role.equals("VET")) {
            if (request.getClinicName() == null || request.getClinicName().isBlank()
                    || request.getClinicPhoneNumber() == null || request.getClinicPhoneNumber().isBlank()) {
                throw new IllegalArgumentException("Clinic name and phone number are required for VET users");
            }

            clinic = clinicService.create(
                    request.getClinicName().trim(),
                    request.getClinicAddress(),
                    request.getClinicPhoneNumber().trim()
            );

            account = new Veterinarian(
                    request.getUsername(),
                    request.getPassword(),
                    request.getFirstName().trim(),
                    request.getLastName().trim(),
                    request.getEmail().trim(),
                    request.getPhoneNumber().trim(),
                    clinic
            );
        } else {
            if (request.getClinicName() == null || request.getClinicName().isBlank()) {
                throw new IllegalArgumentException("Clinic name is required for USER users");
            }

            clinic = clinicService.findByName(request.getClinicName().trim());
            if (clinic == null) {
                throw new IllegalArgumentException("Clinic not found");
            }

            account = new Owner(request.getUsername(),
                    request.getPassword(),
                    request.getFirstName().trim(),
                    request.getLastName().trim(),
                    request.getEmail().trim(),
                    request.getPhoneNumber().trim(),
                    clinic
            );
        }
        User savedUser = authService.save(account);
        return new UserResponse(savedUser.getId(),
                savedUser.getUsername(),
                savedUser.getRole()
        );
        }


    @PostMapping("/login")
    public String login(@Valid @RequestBody LoginRequest request) {
        boolean isValid = authService.login(request.getUsername(), request.getPassword());
        if (!isValid) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Username or password is incorrect");
        }
        return jwtService.generateToken(request.getUsername());
    }

    @GetMapping("/me")
    public CurrentUserResponse getCurrentUser() {
        User user = currentUserService.getCurrentUser();
        Clinic clinic = user.getClinic();

        Long clinicId = null;
        String clinicName = null;

        if (clinic != null){
            clinicId = clinic.getId();
            clinicName = clinic.getName();
        }

        Long veterinarianId = null;
        String veterinarianName = null;

        if(user instanceof Veterinarian){
            Veterinarian veterinarian = (Veterinarian) user;
            veterinarianId = veterinarian.getId();
            veterinarianName = veterinarian.getFirstName() + " " + veterinarian.getLastName();
        }
        return new CurrentUserResponse(user.getId(),
                                        user.getUsername(),
                                        user.getRole(),
                                        veterinarianId,
                                        veterinarianName,
                                        clinicId,
                                        clinicName);
    }


}