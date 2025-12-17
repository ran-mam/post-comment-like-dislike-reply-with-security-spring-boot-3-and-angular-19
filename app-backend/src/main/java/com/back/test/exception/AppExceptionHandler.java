package com.back.test.exception;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AppExceptionHandler {
	
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public Map<String, String> handleInvalidArgument(MethodArgumentNotValidException ex) {
		Map<String, String> errorMap = new HashMap<>();
		ex.getBindingResult().getFieldErrors().forEach(error -> {
			errorMap.put(error.getField(), error.getDefaultMessage());
		});
		return errorMap;
	}
	
	@ExceptionHandler(ConfirmPasswordExcpetion.class)
    public ResponseEntity<Object> handleYourException(ConfirmPasswordExcpetion ex) {
		ExceptionResponseConfirmPassword res = new ExceptionResponseConfirmPassword(
				ex.getMessage(),
				ZonedDateTime.now(ZoneId.of("Z"))
		);
		
        return new ResponseEntity<>(res,HttpStatus.BAD_REQUEST);
    }
	
	@ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Object> handleYourException(RuntimeException ex) {
		ExceptionResponseApi res = new ExceptionResponseApi(
				ex.getMessage(),
				ZonedDateTime.now(ZoneId.of("Z"))
		);
		
        return new ResponseEntity<>(res,HttpStatus.BAD_REQUEST);
    }
}
