package com.example.BackendJavaLoginandSignupPage.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.BackendJavaLoginandSignupPage.Model.User;
import com.example.BackendJavaLoginandSignupPage.ServiceImp.EmailService;
import com.example.BackendJavaLoginandSignupPage.ServiceImp.UserService;



@RestController
@RequestMapping("/api/auth")
public class UserController {
	
	private int storedOtp;
	
	 @Autowired
	 private EmailService emailService;
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/signup")
	public ResponseEntity<?> registerUser(@RequestBody User user){
		try {
			User newUser = userService.registerUser(user);
			storedOtp = emailService.sendVerificationEmail(newUser.getEmail());
			System.out.println("Generated OTP: " + storedOtp);
			return ResponseEntity.ok("OTP sent to "+ newUser.getEmail());
		}
		catch(Exception e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	
	@PostMapping("/verify")
    public String verify(@RequestParam int otp) {
        if (otp == storedOtp) {
            return "Verification successful!";
        } else {
            return "Invalid OTP!";
        }
    }
	
	@PutMapping("/reset-password")
	public String updatePasswordByEmail(@RequestParam("email") String email, @RequestParam("password") String password) throws Exception {
		return userService.updatePasswordByEmail(email, password);
	}
	
	@GetMapping("/getByEmail")
	public User getUserByEmail(@RequestParam String email) throws Exception {
		return userService.getUserByEmail(email);
	}
	
	@GetMapping("/login")
	public String loginuser(@RequestParam("email") String email, @RequestParam("password") String password) throws Exception {
		return userService.loginUser(email, password);
	}
}