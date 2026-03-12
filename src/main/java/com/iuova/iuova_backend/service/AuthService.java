package com.iuova.iuova_backend.service;

import com.iuova.iuova_backend.exception.ResourceNotFoundException;
import com.iuova.iuova_backend.model.dto.request.LoginRequest;
import com.iuova.iuova_backend.model.dto.request.RegisterRequest;
import com.iuova.iuova_backend.model.dto.response.LoginResponse;
import com.iuova.iuova_backend.model.entity.ClientProfile;
import com.iuova.iuova_backend.model.entity.User;
import com.iuova.iuova_backend.model.entity.VendorProfile;
import com.iuova.iuova_backend.model.enums.UserStatus;
import com.iuova.iuova_backend.model.enums.UserType;
import com.iuova.iuova_backend.repository.ClientProfileRepository;
import com.iuova.iuova_backend.repository.UserRepository;
import com.iuova.iuova_backend.repository.VendorProfileRepository;
import com.iuova.iuova_backend.security.JwtTokenProvider;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final ClientProfileRepository clientProfileRepository;
    private final VendorProfileRepository vendorProfileRepository;
    private final JwtTokenProvider jwtTokenProvider;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthService(UserRepository userRepository,
                       ClientProfileRepository clientProfileRepository,
                       VendorProfileRepository vendorProfileRepository,
                       JwtTokenProvider jwtTokenProvider) {

        this.userRepository = userRepository;
        this.clientProfileRepository = clientProfileRepository;
        this.vendorProfileRepository = vendorProfileRepository;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    // ================= REGISTER =================

    public String register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        User user = User.builder()
                .email(request.getEmail())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .userType(request.getUserType())
                .status(UserStatus.ACTIVE)
                .build();

        User savedUser = userRepository.save(user);

        // CLIENT PROFILE
        if (savedUser.getUserType() == UserType.CLIENT) {

            ClientProfile profile = ClientProfile.builder()
                    .user(savedUser)
                    .companyName("")
                    .build();

            clientProfileRepository.save(profile);

        }

        // VENDOR PROFILE
        if (savedUser.getUserType() == UserType.VENDOR) {

            VendorProfile profile = VendorProfile.builder()
                    .user(savedUser)
                    .companyName(request.getCompanyName())
                    .category(request.getCategory())
                    .location(request.getLocation())
                    .contactPerson(request.getContactPerson())
                    .contactPhone(request.getContactPhone())
                    .verified(false)
                    .build();

            vendorProfileRepository.save(profile);
        }

        return "User registered successfully";
    }

    // ================= LOGIN =================

    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid credentials");
        }

        // 🔴 Vendor approval check
        if (user.getUserType() == UserType.VENDOR) {

            VendorProfile vendor = vendorProfileRepository
                    .findByUser(user)
                    .orElseThrow(() -> new ResourceNotFoundException("Vendor profile not found"));

            if (!vendor.getVerified()) {
                throw new RuntimeException("Vendor account not approved by admin");
            }
        }

        String token = jwtTokenProvider.generateToken(
                user.getEmail(),
                user.getUserType().name()
        );

        return LoginResponse.builder()
                .token(token)
                .role(user.getUserType().name())
                .build();
    }
}