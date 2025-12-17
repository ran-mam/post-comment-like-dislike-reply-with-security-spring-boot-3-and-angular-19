package com.back.test.dto.req;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RegisterReq {
	
	@NotBlank(message = "Insert first name")
	private String firstName;
	
	@NotBlank(message = "Insert last name")
	private String lastName;
	
	@NotNull(message = "Insert phone")
	private Integer phone;
	
	@NotBlank(message = "Insert first name")
	@Email(message = "email invalid")
    private String email;
    
	@NotBlank(message = "Insert passord")
    private String password; 
    
	@NotBlank(message = "Insert confirm password")
    private String confirmPassword;
    
}
