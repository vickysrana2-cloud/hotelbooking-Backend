package com.hotelBookingSystem.hotelBookingSystem.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> handleGeneric(Exception ex) {

		ex.printStackTrace(); // 🔴 TEMP: show real error in console

		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(Map.of("timestamp", LocalDateTime.now(), "status", 500, "error", ex.getMessage()));
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<?> handleValidationErrors(MethodArgumentNotValidException ex) {

		String error = ex.getBindingResult().getFieldErrors().get(0).getDefaultMessage();

		return ResponseEntity.badRequest()
				.body(Map.of("timestamp", LocalDateTime.now(), "status", 400, "error", error));
	}

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<?> handleNotFound(ResourceNotFoundException ex) {
		return build(HttpStatus.NOT_FOUND, ex.getMessage());
	}

	@ExceptionHandler(BookingException.class)
	public ResponseEntity<?> handleBooking(BookingException ex) {
		return build(HttpStatus.BAD_REQUEST, ex.getMessage());
	}

	@ExceptionHandler(PaymentException.class)
	public ResponseEntity<?> handlePayment(PaymentException ex) {
		return build(HttpStatus.BAD_REQUEST, ex.getMessage());
	}

	@ExceptionHandler(UnauthorizedException.class)
	public ResponseEntity<?> handleUnauthorized(UnauthorizedException ex) {
		return build(HttpStatus.FORBIDDEN, ex.getMessage());
	}

	private ResponseEntity<?> build(HttpStatus status, String message) {
		return ResponseEntity.status(status)
				.body(Map.of("timestamp", LocalDateTime.now(), "status", status.value(), "error", message));
	}
}
