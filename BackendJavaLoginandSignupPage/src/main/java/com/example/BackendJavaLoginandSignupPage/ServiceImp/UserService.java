package com.example.BackendJavaLoginandSignupPage.ServiceImp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.BackendJavaLoginandSignupPage.Model.User;
import com.example.BackendJavaLoginandSignupPage.UserRepository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public User registerUser(User user) throws Exception {
        User existingUser = userRepository.findByEmail(user.getEmail());
        if(existingUser != null) {
            throw new Exception("Email is already registered");
        }
        
        // Encode the password before saving
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        
        return userRepository.save(user);
    }

    public User getUserByEmail(String email) throws Exception {
        User user = userRepository.findByEmail(email);
        if(user == null) throw new Exception("Email Id is not registered.");
        else return user;
    }

    public String updatePasswordByEmail(String email, String password) throws Exception {
        User user = userRepository.findByEmail(email);
        if(user != null) {
            // Encode the new password before saving
            String encodedPassword = passwordEncoder.encode(password);
            user.setPassword(encodedPassword);
            userRepository.save(user);
            return "Password updated successfully";
        } else {
            throw new Exception("Email address is not registered.");
        }
    }

    public String loginUser(String email, String password) throws Exception {
        User user = userRepository.findByEmail(email);
        if(user == null) throw new Exception("Invalid Email address");
        
        // Use password encoder to check if the raw password matches the encoded password
        else if(passwordEncoder.matches(password, user.getPassword())) 
            return "Login Successful";
        else 
            throw new Exception("Invalid Password");
    }
}