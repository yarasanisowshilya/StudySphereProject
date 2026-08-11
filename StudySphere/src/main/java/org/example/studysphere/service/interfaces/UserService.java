package org.example.studysphere.service.interfaces;


import org.example.studysphere.dto.request.ForgotPasswordRequest;
import org.example.studysphere.dto.request.LoginRequest;
import org.example.studysphere.dto.request.RegisterRequest;
import org.example.studysphere.dto.request.ResetPasswordRequest;
import org.example.studysphere.dto.response.LoginResponse;
import org.example.studysphere.dto.response.UserResponse;

public interface UserService {

    UserResponse register(RegisterRequest request);
    LoginResponse login(LoginRequest request);
    void forgotPassword(ForgotPasswordRequest request);
    void resetPassword(ResetPasswordRequest request);
}