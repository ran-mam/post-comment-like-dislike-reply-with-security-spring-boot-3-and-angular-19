package com.back.test.entities;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.back.test.entities.enumerate.UserRole;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User extends BaseAuditing implements UserDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String firstName;

	private String lastName;

	private Integer phone;

	private boolean access;

	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	private String password;

	private String email;

	@Enumerated(EnumType.STRING)
	private UserRole role;

	@Lob
	private byte[] imgProfile;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
        final SimpleGrantedAuthority userRole = new SimpleGrantedAuthority(role.name()); // if hasRole ==> ROLE_+  
		return List.of(userRole);
	}

	@Override
	public String getUsername() {
		return email;
	}

}
