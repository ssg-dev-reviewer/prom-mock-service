package com.ssg.api.member.service;

import com.ssg.api.member.exception.SimulatedFailureException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class MemberServiceTest {
    
    private final MemberService memberService = new MemberService(10); // 장애확률 10%
    
    @Test
    @DisplayName("유효한 userId로 검증 시 true 반환 (10% 확률 예외 고려)")
    void validateMember_WithValidUserId_ReturnsTrue() {
        // given
        String userId = "123456";
        int successCount = 0;
        int totalAttempts = 100;
        
        // when - 여러 번 시도해서 성공 케이스를 확인
        for (int i = 0; i < totalAttempts; i++) {
            try {
                boolean result = memberService.validateMember(userId);
                if (result) {
                    successCount++;
                }
            } catch (SimulatedFailureException e) {
                // 예외 발생 시 무시하고 계속 진행
            }
        }
        
        // then - 최소 80% 이상은 성공해야 함 (10% 확률 예외 고려)
        assertTrue(successCount >= 80, 
                "성공률이 예상보다 낮음. 성공: " + successCount + "/" + totalAttempts);
    }
    
    @Test
    @DisplayName("null userId로 검증 시 false 반환 (10% 확률 예외 고려)")
    void validateMember_WithNullUserId_ReturnsFalse() {
        // given
        String userId = null;
        int successCount = 0;
        int totalAttempts = 100;
        
        // when - 여러 번 시도해서 성공 케이스를 확인
        for (int i = 0; i < totalAttempts; i++) {
            try {
                boolean result = memberService.validateMember(userId);
                if (!result) {
                    successCount++;
                }
            } catch (SimulatedFailureException e) {
                // 예외 발생 시 무시하고 계속 진행
            }
        }
        
        // then - 최소 80% 이상은 false를 반환해야 함 (10% 확률 예외 고려)
        assertTrue(successCount >= 80, 
                "false 반환률이 예상보다 낮음. false 반환: " + successCount + "/" + totalAttempts);
    }
    
    @Test
    @DisplayName("빈 문자열 userId로 검증 시 false 반환 (10% 확률 예외 고려)")
    void validateMember_WithEmptyUserId_ReturnsFalse() {
        // given
        String userId = "";
        int successCount = 0;
        int totalAttempts = 100;
        
        // when - 여러 번 시도해서 성공 케이스를 확인
        for (int i = 0; i < totalAttempts; i++) {
            try {
                boolean result = memberService.validateMember(userId);
                if (!result) {
                    successCount++;
                }
            } catch (SimulatedFailureException e) {
                // 예외 발생 시 무시하고 계속 진행
            }
        }
        
        // then - 최소 80% 이상은 false를 반환해야 함 (10% 확률 예외 고려)
        assertTrue(successCount >= 80, 
                "false 반환률이 예상보다 낮음. false 반환: " + successCount + "/" + totalAttempts);
    }
    
    @Test
    @DisplayName("공백만 있는 userId로 검증 시 false 반환 (10% 확률 예외 고려)")
    void validateMember_WithBlankUserId_ReturnsFalse() {
        // given
        String userId = "   ";
        int successCount = 0;
        int totalAttempts = 100;
        
        // when - 여러 번 시도해서 성공 케이스를 확인
        for (int i = 0; i < totalAttempts; i++) {
            try {
                boolean result = memberService.validateMember(userId);
                if (!result) {
                    successCount++;
                }
            } catch (SimulatedFailureException e) {
                // 예외 발생 시 무시하고 계속 진행
            }
        }
        
        // then - 최소 80% 이상은 false를 반환해야 함 (10% 확률 예외 고려)
        assertTrue(successCount >= 80, 
                "false 반환률이 예상보다 낮음. false 반환: " + successCount + "/" + totalAttempts);
    }
    
    @Test
    @DisplayName("10% 확률로 SimulatedFailureException 발생 가능성 확인")
    void validateMember_MayThrowSimulatedFailureException() {
        // given
        String userId = "123456";
        int exceptionCount = 0;
        int totalAttempts = 1000;
        
        // when
        for (int i = 0; i < totalAttempts; i++) {
            try {
                memberService.validateMember(userId);
            } catch (SimulatedFailureException e) {
                exceptionCount++;
            }
        }
        
        // then
        // 10% 확률이므로 대략 5%~15% 범위 내에서 예외가 발생해야 함
        double exceptionRate = (double) exceptionCount / totalAttempts;
        assertTrue(exceptionRate >= 0.05 && exceptionRate <= 0.15, 
                "예외 발생률이 예상 범위를 벗어남: " + exceptionRate);
    }
} 