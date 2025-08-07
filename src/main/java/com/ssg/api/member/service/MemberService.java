package com.ssg.api.member.service;

import com.ssg.api.member.exception.SimulatedFailureException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Random;

@Slf4j
@Service
public class MemberService {
    
    private final Random random = new Random();
    private final int failureRate;

    // 장애 확률을 application.properties에서 주입받음
    public MemberService(@Value("${member.simulate-failure-rate:10}") int failureRate) {
        this.failureRate = failureRate;
    }
    
    /**
     * 회원 정보 검증
     * X-USER-ID 헤더 값의 유무에 따라 true/false 반환
     * 장애 확률(failureRate%)로 장애 시뮬레이션 예외 발생
     * 
     * @param userId 헤더에서 추출한 사용자 ID
     * @return 검증 결과 (true: 유효한 사용자, false: 유효하지 않은 사용자)
     * @throws SimulatedFailureException 장애 상황 시뮬레이션
     */
    public boolean validateMember(String userId) {
        log.info("회원 검증 시작 - userId: {}", userId);
        
        // 장애 확률에 따라 장애 시뮬레이션 예외 발생
        if (random.nextInt(100) < failureRate) {
            log.error("장애 상황 발생 - {}% 확률로 500 에러 반환", failureRate);
            throw new SimulatedFailureException("Internal Server Error - 장애 상황 시뮬레이션");
        }
        
        // X-USER-ID 헤더 값 유무에 따른 검증
        boolean isValid = userId != null && !userId.trim().isEmpty();
        
        log.info("회원 검증 완료 - userId: {}, isValid: {}", userId, isValid);
        
        return isValid;
    }
} 