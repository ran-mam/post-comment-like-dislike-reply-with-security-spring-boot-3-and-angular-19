package com.back.test.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.back.test.dto.res.AuthRes;
import com.back.test.dto.res.ResponseApi;
import com.back.test.dto.req.AuthReq;
import com.back.test.dto.req.RegisterReq;
import com.back.test.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

	private final AuthService authService;

	@PostMapping("/login")
	public ResponseEntity<AuthRes> login(@RequestBody @Valid AuthReq req) {
		return ResponseEntity.ok(authService.authenticate(req));
	}

	@PostMapping("/register")
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<ResponseApi> regiser(@RequestBody @Valid RegisterReq req) {
		return ResponseEntity.ok(authService.register(req));
	}
}
