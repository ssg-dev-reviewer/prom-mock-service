package com.ssg.api.member.exception;

/**
 * 장애 상황 시뮬레이션을 위한 커스텀 예외
 * 10% 확률로 발생하는 의도적인 장애 상황을 표현
 */
public class SimulatedFailureException extends RuntimeException {
    
    public SimulatedFailureException(String message) {
        super(message);
    }
    
    public SimulatedFailureException(String message, Throwable cause) {
        super(message, cause);
    }
} 