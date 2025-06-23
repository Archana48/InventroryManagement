package com.organicsattva.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.organicsattva.dto.RegisterRequest;
import com.organicsattva.entity.Otp;
import com.organicsattva.entity.User;
import com.organicsattva.exception.CustomerNotFoundException;
import com.organicsattva.repository.OtpRepository;
import com.organicsattva.repository.UserRepository;
import com.organicsattva.service.AuthService;
import com.organicsattva.service.AuthServiceImpl;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RequestMapping("/api/v1/auth")
@RestController
public class AuthController
{
    private final AuthServiceImpl authServiceImpl;
    
    @Autowired
    private AuthService authService;
    
    
    @Autowired
    private OtpRepository otpRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    public AuthController(AuthServiceImpl authServiceImpl) {
        this.authServiceImpl = authServiceImpl;
    }

    @GetMapping("/all")
    public ResponseEntity<?> findAll(){
        return ResponseEntity.status(200).body(authServiceImpl.getAllUser());
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequest user) throws Exception
    {
        System.out.println("Register" +user.toString());
        return ResponseEntity.status(201).body(authServiceImpl.createUser(user));
    }
    @RequestMapping(value="/confirm-account", method= {RequestMethod.GET, RequestMethod.POST})
	public ResponseEntity<?> confirmUserAccount(@RequestParam("token") String confirmationToken) {
	    return authService.confirmEmail(confirmationToken);
	}

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> loginData){
    	
    	
    	String email = loginData.get("email");
	    String password = loginData.get("password");
	    User user =authService.findByUserEmail(email);
	    if (user != null) {
	        if (user.getIsEnabled()) {
	            if (passwordEncoder.matches(password, user.getPassword())) {
	                return ResponseEntity.ok("Login successful!");
	            } else {
	                return ResponseEntity.status(401).body("Invalid email or password");
	            }
	        } else {
	            return ResponseEntity.status(401).body("Please verify your email before logging in.");
	        }
	    } else {
	        return ResponseEntity.status(401).body("Invalid email or password");
	    }
	}
    
    @GetMapping("/role")
    public ResponseEntity<?> getUserRole(@RequestParam("email") String email) {
        User user = authService.findByUserEmail(email);
        if (user != null) {
            String role = user.getRole(); // Assuming the role is stored in the 'role' field of the User entity
            return ResponseEntity.status(200).body(role);
        } else {
            return ResponseEntity.status(404).body("User not found");
        }
    }

    @GetMapping("/")
    public ResponseEntity<?> getUser(@PathVariable Long userId){
        return ResponseEntity.status(200).body(authServiceImpl.getLoggedInUser());
    }


    
    @PostMapping("/initiate-password-reset")
    public ResponseEntity<?> initiatePasswordReset(@RequestParam String email) {
    	System.out.println("Receved email:"+email);
        ResponseEntity<String> response = authService.initiatePasswordReset(email);
        if (response.getStatusCode().is2xxSuccessful()) {
            return ResponseEntity.ok(response.getBody());
        } else {
            return ResponseEntity.badRequest().body(response.getBody());
        }
    }

    @PostMapping("/reset-password-with-otp")
    public ResponseEntity<?> resetPasswordWithOtp(
        @RequestParam String email,
        @RequestParam String userOtp,
        @RequestParam(required = false) String newPassword
    ) {
        List<Otp> otpEntities = otpRepository.findByEmail(email);

        for (Otp otpEntity : otpEntities) {
            if (otpEntity.getOtp().equals(userOtp)) {
                if (newPassword == null) {
                    return ResponseEntity.ok("OTP verified. Please enter a new password.");
                } else {
                    User user = userRepository.findByEmail(email);

                    if (user == null) {
                        return ResponseEntity.badRequest().body("Error: User not found");
                    }      
                    // Encode the new password before saving it
                    String encodedPassword = passwordEncoder.encode(newPassword);
                    user.setPassword(encodedPassword);
                    userRepository.save(user);
                    otpRepository.delete(otpEntity);

                    return ResponseEntity.ok("Password reset successful");
                }
            }
        }
        return ResponseEntity.badRequest().body("Invalid OTP or OTP expired.");
    }
    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteUserByEmail(@RequestParam String email) {
        // Call the service method to delete the user by email
        ResponseEntity<String> response = authService.deleteUserByEmail(email);

        if (response.getStatusCode().is2xxSuccessful()) {
            return ResponseEntity.ok(response.getBody());
        } else {
            return ResponseEntity.badRequest().body(response.getBody());
        }
    }
  

}

