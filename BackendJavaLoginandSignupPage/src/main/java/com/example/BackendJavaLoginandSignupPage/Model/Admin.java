package com.example.BackendJavaLoginandSignupPage.Model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Pattern.Flag;
import jakarta.validation.constraints.Size;

@Entity
public class Admin {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Pattern(regexp="^[A-Z][a-z]{2,11}( [A-Z][a-z]{2,11})*$")
	private String name;
	
	@Pattern(regexp = "[a-z0-9+._]+@[a-z]+[0-9]*[a-z.]*\\.[a-z]{2,3}",flags = Pattern.Flag.CASE_INSENSITIVE)
	private String email;
	
	//@Pattern(regexp="[a-z]+[A-z]+[0-9]+[!@#$%^&*.]+",message = "Password should contain atleast one uppcase,lowercase,digit,special character(!@#$%^&*.).")
	//@Size(min = 6, max = 12, message = "Password length should be between 6 to 12 letters.")
	@Column(length = 60) 
	private String password;
	public Admin() {
		
	}

	public Admin(int id, @Pattern(regexp = "^[A-Z][a-z]{2,11}( [A-Z][a-z]{2,11})*$") String name,
			@Pattern(regexp = "[a-z0-9+._]+@[a-z]+[0-9]*[a-z.]*\\.[a-z]{2,3}", flags = Flag.CASE_INSENSITIVE) String email,
			@Pattern(regexp = "[a-z]+[A-z]+[0-9]+[!@#$%^&*.]+", message = "Password should contain atleast one uppcase,lowercase,digit,special character(!@#$%^&*.).") @Size(min = 6, max = 12, message = "Password length should be between 6 to 12 letters.") String password) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}
