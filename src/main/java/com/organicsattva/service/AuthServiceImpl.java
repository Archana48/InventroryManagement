package com.organicsattva.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.mail.internet.MimeMessage;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.organicsattva.config.TokenProvider;
import com.organicsattva.dto.RegisterRequest;
import com.organicsattva.entity.ConfirmationToken;
import com.organicsattva.entity.Otp;
import com.organicsattva.entity.Permissions;
import com.organicsattva.entity.Role;
import com.organicsattva.entity.Roles;
import com.organicsattva.entity.User;
import com.organicsattva.repository.ConfirmationTokenRepository;
import com.organicsattva.repository.OtpRepository;
import com.organicsattva.repository.PermissionsRepository;
import com.organicsattva.repository.RolesRepository;
import com.organicsattva.repository.UserRepository;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {
    private UserRepository userRepository;
    private RolesRepository rolesRepository;
     private PasswordEncoder passwordEncoder;
    private AuthenticationManager authenticationManager;
    private TokenProvider tokenProvider;
    @Autowired
    private OtpRepository otpRepository;
    
    @Autowired
    private PermissionsRepository permissionsRepository;
    @Autowired
    private OtpService otpService;
    @Autowired
    private JavaMailSender emailSender;
    
    
    @Autowired
    ConfirmationTokenRepository confirmationTokenRepository;

    @Autowired
    EmailService emailService;
    public AuthServiceImpl(UserRepository userRepository, RolesRepository rolesRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, TokenProvider tokenProvider) {
        this.userRepository = userRepository;
        this.rolesRepository = rolesRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.tokenProvider = tokenProvider;
    }



	@Override
	 public ResponseEntity<?> createUser(RegisterRequest registerRequest) throws Exception
   {
       User user1 = userRepository.findByEmail(registerRequest.getEmail());

       if(user1 != null){
           throw new Exception("User already exists with given email.");
       }

       User user = new User();
       user.setEmail(registerRequest.getEmail());
       user.setFirstName(registerRequest.getFirstName());
       user.setLastName(registerRequest.getLastName());
       user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));

       user.setContactNumber(registerRequest.getContactNumber());


       Roles roles = rolesRepository.findByRoleName(Role.valueOf(registerRequest.getRoles().toUpperCase()));
       user.getRoles().add(roles);
       user.setRole(registerRequest.getRoles());
       user.setIsEnabled(false);
       userRepository.save(user);
       if ("USER".equals(registerRequest.getRoles())) {
           Permissions permission = new Permissions();
           permission.setEmail(registerRequest.getEmail());
           permission.setInventory(false);
           permission.setSales(false);
           permission.setProduction(false);
           permission.setRoasting(false);
           permission.setMixing(false);
           permission.setPackaging(false);
           permission.setProcessing(false);
           permission.setCustomer(false);
           permission.setVendor(false);
           permission.setWarehouse(false);
           permission.setTransaction(false);
           permission.setInventorystatus(false);
           permissionsRepository.save(permission);
       }
      
       ConfirmationToken confirmationToken = new ConfirmationToken(user);

       confirmationTokenRepository.save(confirmationToken);

       try {
           MimeMessage message = emailSender.createMimeMessage();
           MimeMessageHelper helper = new MimeMessageHelper(message, true);
           helper.setTo(registerRequest.getEmail());
           helper.setSubject("Complete Registration!");

           String htmlContent = "<html><body>"
               + "<p>To confirm your account, please click the following Button:</p>"
               + "<p><a href='http://localhost:8080/api/v1/auth/confirm-account?token=" + confirmationToken.getConfirmationToken() + "'>Click here to confirm</a></p>"
               + "</body></html>";

           helper.setText(htmlContent, true);

           emailSender.send(message);
       } catch (Exception e) {
           // Handle any exceptions here
           return ResponseEntity.badRequest().body("Error sending the confirmation email.");
       }

       System.out.println("Confirmation Token: " + confirmationToken.getConfirmationToken());

       return ResponseEntity.ok("Verify email by the link sent on your email address");
   }

    @Override
    public ResponseEntity<?> confirmEmail(String confirmationToken) {
        ConfirmationToken token = confirmationTokenRepository.findByConfirmationToken(confirmationToken);

        if (token != null) {
            User user = token.getUserEntity();
            user.setIsEnabled(true);
            userRepository.save(user);
            // Delete the confirmation token to prevent further use
            confirmationTokenRepository.delete(token);
            return ResponseEntity.ok("Email verified successfully!");
        }

        return ResponseEntity.badRequest().body("Error: Couldn't verify email");
    }


    @Override
    public ResponseEntity<?> loginUser(String userEmail,String userPassword) {
        User user = userRepository.findByEmail(userEmail);

        List<Roles> roleList = new ArrayList<>(user.getRoles());
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userEmail, userPassword));
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String token = tokenProvider.generateToken(authentication);

        if (user != null && user.getPassword().equals(userPassword)) {
            return ResponseEntity.ok("Login successful!"); // Simple response for successful login
        } else {
            return ResponseEntity.status(401).body("Invalid email or password");
        }
    }

	
	@Override
    public Optional<User> getUser(Long userId){
        getLoggedInUser();
        return userRepository.findById(userId);
    }
	
	@Override
    public User getLoggedInUser(){
        UserDetails userDetails = (UserDetails)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        System.out.println("User Details"+userDetails.toString());
        return userRepository.findByEmail(userDetails.getUsername());
    }
	
	@Override
    public User updateUser(User user){
        User user1 = getLoggedInUser();
        user1.setFirstName(user.getFirstName());
        user1.setLastName(user.getLastName());
        user1.setEmail(user.getEmail());
        user1.setPassword(user.getPassword());

        return userRepository.save(user1);
    }
	
	
	
	@Override
    public List<User> getAllUser(){
        return userRepository.findAll();
    }
	


    @Override
    public ResponseEntity<String> resetPassword(String email, String newPassword) {
        User user = userRepository.findByEmailIgnoreCase(email);

        if (user == null) {
            return ResponseEntity.badRequest().body("Error: User not found");
        }

        String otp = otpService.generateOtp();
        otpService.sendOtpEmail(email, otp);

        // Store the OTP and the associated user in the database
        Otp otpEntity = new Otp();
        otpEntity.setEmail(email);
        otpEntity.setOtp(otp);
        otpRepository.save(otpEntity);

        return ResponseEntity.ok("OTP sent to your email for password reset");
    }

    
    
    @Override
    public ResponseEntity<String> resetPasswordWithOtp(String userEmail, String userOtp, String newPassword) {
        List<Otp> otpEntities = otpRepository.findByEmail(userEmail);

        for (Otp otpEntity : otpEntities) {
            if (otpEntity.getOtp().equals(userOtp)) {
                User user = userRepository.findByEmailIgnoreCase(userEmail);

                if (user == null) {
                    return ResponseEntity.badRequest().body("Error: User not found");
                }

                // Update the user's password and save to the database
                user.setPassword(newPassword);
                userRepository.save(user);

                // Password reset successful, delete the OTP entry
                otpRepository.delete(otpEntity);

                return ResponseEntity.ok("Password reset successful");
            }
        }

        return ResponseEntity.badRequest().body("Invalid OTP or OTP expired.");
    }



    @Override
    public ResponseEntity<String> initiatePasswordReset(String email) {
        User user = userRepository.findByEmailIgnoreCase(email);

        if (user == null) {
            return ResponseEntity.badRequest().body("Error: User not found");
        }

        String otp = otpService.generateOtp();
        otpService.sendOtpEmail(email, otp);

        // Store the OTP and the associated user in the database
        Otp otpEntity = new Otp();
        otpEntity.setEmail(email);
        otpEntity.setOtp(otp);
        otpRepository.save(otpEntity);

        return ResponseEntity.ok("OTP sent to your email for password reset");
    }
    @Override
    public User findByUserEmail(String email) {
        return userRepository.findByEmailIgnoreCase(email);
    }



	@Override
	public ResponseEntity<String> deleteUserByEmail(String email) {
		 User user = userRepository.findByEmail(email);
	        if (user != null) {
	            userRepository.delete(user);
	            return ResponseEntity.ok("User with email " + email + " has been deleted successfully.");
	        } else {
	            return ResponseEntity.badRequest().body("User not found");
	        }
	}

}
