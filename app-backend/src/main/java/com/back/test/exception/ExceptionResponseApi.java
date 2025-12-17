package com.back.test.exception;

import java.time.ZonedDateTime;

public record ExceptionResponseApi(
		String message,
		ZonedDateTime timeStamp) {
}
