package com.back.test.service;

import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.back.test.dto.res.AuthRes;
import com.back.test.dto.res.ResponseApi;
import com.back.test.dto.req.AuthReq;
import com.back.test.dto.req.RegisterReq;
import com.back.test.entities.User;
import com.back.test.entities.enumerate.UserRole;
import com.back.test.exception.ConfirmPasswordExcpetion;
import com.back.test.repository.UserRepo;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

	private final JwtService jwtService;
	private final AuthenticationManager authManager;
	private final UserRepo userRepo;
	private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
	private final ModelMapper modelMapper;

	@Transactional
	public ResponseApi register(RegisterReq req) {
		if (userRepo.existsByEmail(req.getEmail())) {
			throw new RuntimeException("Email already exist");
		} else {
			User user = modelMapper.map(req, User.class);
			if (!req.getPassword().equals(req.getConfirmPassword()))
				throw new ConfirmPasswordExcpetion("Confirm password is not equals password");
			user.setPassword(encoder.encode(req.getPassword()));
			user.setAccess(true);
			user.setRole(UserRole.MEMBER);

			userRepo.save(user);
			return new ResponseApi("Create account successfully");
		}
	}

	public AuthRes authenticate(AuthReq req) {
		User user = userRepo.findByEmail(req.getEmail()).orElse(null);

		Authentication authentication = authManager
				.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
		if (authentication.isAuthenticated()) {
			return new AuthRes(user.getId(), jwtService.generateToken(req.getEmail()));
		}
		return null;
	}
}
