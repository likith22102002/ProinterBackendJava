package com.example.BackendJavaLoginandSignupPage.ServiceImp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BackendJavaLoginandSignupPage.Model.User;
import com.example.BackendJavaLoginandSignupPage.UserRepository.UserRepository;



@Service
public class AdminService {
	
	@Autowired
	public UserRepository userRepository;
	
	public List<User> listAllUsers() {
		return userRepository.findAll();
	}
}
