package org.example.studysphere.service.impl;


import org.example.studysphere.dto.request.LoginRequest;
import org.example.studysphere.dto.request.RegisterRequest;
import org.example.studysphere.dto.response.LoginResponse;
import org.example.studysphere.dto.response.UserResponse;
import org.example.studysphere.entity.User;
import org.example.studysphere.exception.EmailAlreadyExistsException;
import org.example.studysphere.exception.InvalidCredentialsException;
import org.example.studysphere.repository.PasswordResetTokenRepository;
import org.example.studysphere.repository.UserRepository;
import org.example.studysphere.service.interfaces.EmailService;
import org.example.studysphere.service.interfaces.UserService;
import org.example.studysphere.service.jwt.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import org.example.studysphere.entity.PasswordResetToken;
import org.example.studysphere.dto.request.ForgotPasswordRequest;
import java.util.UUID;
import org.example.studysphere.dto.request.ResetPasswordRequest;
import org.example.studysphere.entity.PasswordResetToken;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final EmailService emailService;


    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           JwtService jwtService,
                           PasswordResetTokenRepository passwordResetTokenRepository,
                           EmailService emailService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.passwordResetTokenRepository = passwordResetTokenRepository;
        this.emailService = emailService;
    }


    @Override
    public UserResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        User savedUser = userRepository.save(user);

        UserResponse response = new UserResponse();
        response.setId(savedUser.getId());
        response.setName(savedUser.getName());
        response.setEmail(savedUser.getEmail());

        return response;
    }
    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new InvalidCredentialsException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid email or password");
        }

        String token = jwtService.generateToken(user.getEmail());

        return new LoginResponse(token);
    }
    @Override
    public void forgotPassword(ForgotPasswordRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        passwordResetTokenRepository.findByUser(user)
                .ifPresent(passwordResetTokenRepository::delete);

        String token = UUID.randomUUID().toString();

        PasswordResetToken resetToken = new PasswordResetToken();

        resetToken.setToken(token);

        resetToken.setExpiryTime(
                LocalDateTime.now().plusMinutes(30));

        resetToken.setUser(user);

        passwordResetTokenRepository.save(resetToken);

        String link =
                "http://localhost:8081/reset-password.html?token=" + token;

        emailService.sendEmail(

                user.getEmail(),

                "Reset Password",

                "Click the link below to reset your password:\n\n"
                        + link

        );

    }
    @Override
    public void resetPassword(ResetPasswordRequest request) {

        PasswordResetToken resetToken = passwordResetTokenRepository
                .findByToken(request.getToken())
                .orElseThrow(() ->
                        new RuntimeException("Invalid reset token"));

        if (resetToken.getExpiryTime().isBefore(LocalDateTime.now())) {

            throw new RuntimeException("Reset token has expired");

        }

        User user = resetToken.getUser();

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));

        userRepository.save(user);

        passwordResetTokenRepository.delete(resetToken);

    }
}