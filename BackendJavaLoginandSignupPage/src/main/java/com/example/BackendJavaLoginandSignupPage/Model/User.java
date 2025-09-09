package com.example.BackendJavaLoginandSignupPage.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;




@Entity
@Table(name= " users")
public class User {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	

	@NotBlank(message = "Username is required")
	@Size(min = 2, max = 50, message = " Username must be between 20 and 50 characters")
    private String username;
	
	@NotBlank(message=" Email is required")
    @Email(message = "Email should be valid")
    @Column(unique = true)
    private String email;
    
	@NotBlank(message = "Password is required")
	//@Pattern(
			//regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!#%?&])[A-Za-z\\d@$!%*?&]{8,}$", // check this 
			//message= " Password must be at l//east 8 characters and include uppercase, lowercase, number")
	@Column(length = 60) 
	private String password;
	public User() {
		
	}
	public User(Long id,
			@NotBlank(message = "Username is required") @Size(min = 2, max = 50, message = " Username must be between 20 and 50 characters") String username,
			@NotBlank(message = " Email is required") @Email(message = "Email should be valid") String email,
			@NotBlank(message = "Password is required") @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!#%?&])[A-Za-z\\d@$!%*?&]{8,}$", message = " Password must be at least 8 characters and include uppercase, lowercase, number") String password) {
		super();
		this.id = id;
		this.username = username;
		this.email = email;
		this.password = password;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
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

