package com.back.test.exception;

import java.time.ZonedDateTime;

public record ExceptionResponseConfirmPassword (
		String confirmPassword, // define message to confirmPassword in response object
		ZonedDateTime timeStamp) {
}
