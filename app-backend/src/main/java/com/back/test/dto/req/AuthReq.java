package com.back.test.dto.req;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AuthReq {
	
	@NotBlank(message = "Insert email")
	@Email(message = "Email invalid")
	private String email;
	
	@NotBlank(message = "Insert email")
	private String password;
	
}
