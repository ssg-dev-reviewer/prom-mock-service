package com.ssg.api.member.exception;

import com.ssg.api.member.dto.ResponseDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

	/**
	 * SimulatedFailureException 처리 (10% 확률로 발생하는 장애 상황)
	 */
	@ExceptionHandler(SimulatedFailureException.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public ResponseEntity<ResponseDto<Void>> handleSimulatedFailureException(SimulatedFailureException e) {
		log.error("SimulatedFailureException 발생: {}", e.getMessage(), e);

		ResponseDto<Void> response = ResponseDto.error(500, "Internal Server Error");
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	}

	/**
	 * 일반적인 예외 처리
	 */
	@ExceptionHandler(Exception.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public ResponseEntity<ResponseDto<Void>> handleException(Exception e) {
		log.error("예상치 못한 예외 발생: {}", e.getMessage(), e);

		ResponseDto<Void> response = ResponseDto.error(500, "Internal Server Error");
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	}
} 