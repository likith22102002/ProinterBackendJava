package com.example.BackendJavaLoginandSignupPage.ServiceImp;


import java.security.SecureRandom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
	
	@Autowired
	private JavaMailSender javaMailSender;
	
	private final SecureRandom random = new SecureRandom();
	
	public int sendVerificationEmail(String to) {
		int code = 1000 + random.nextInt(9000);
		try {
			SimpleMailMessage mail = new SimpleMailMessage();
			mail.setTo(to);
			mail.setSubject("Email Verification");
	        mail.setText("Your OTP is: " + code);
			mail.setFrom("likithlakshminnaryan@gmail.com");
			System.out.println("Mail sent successfully to " + to);
			javaMailSender.send(mail);
		} catch (Exception e) {
//			return ResponseEntity.badRequest().body("Exception while sendEmail: "+e.getMessage());
			System.err.print("Exception while sendEmail:"+ e);
		}
		return code;
	}
}

