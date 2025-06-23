package com.organicsattva.service;


import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;

import com.organicsattva.dto.RegisterRequest;
import com.organicsattva.entity.User;

public interface AuthService {
    ResponseEntity<?> loginUser(String userEmail,String userPassword);
    Optional<User> getUser(Long userId);
    User getLoggedInUser();
    User updateUser(User user);
    ResponseEntity<String> resetPassword(String userEmail, String newPassword);
 	ResponseEntity<String> resetPasswordWithOtp(String userEmail, String newPassword, String userOtp);
 	ResponseEntity<String> initiatePasswordReset(String email);
    List<User> getAllUser();
    ResponseEntity<?> createUser(RegisterRequest registerRequest)throws Exception;
    ResponseEntity<?> confirmEmail(String confirmationToken);
    User findByUserEmail(String email);
    ResponseEntity<String> deleteUserByEmail(String email);
   
}
