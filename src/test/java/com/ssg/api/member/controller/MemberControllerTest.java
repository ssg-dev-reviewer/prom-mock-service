package com.ssg.api.member.controller;

import com.ssg.api.member.exception.SimulatedFailureException;
import com.ssg.api.member.service.MemberService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MemberController.class)
class MemberControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private MemberService memberService;
    
    @BeforeEach
    void setUp() {
        // 기본 설정
    }
    
    @Test
    @DisplayName("X-USER-ID 헤더가 있는 경우 true 반환")
    void validateMember_WithUserId_ReturnsTrue() throws Exception {
        // given
        String userId = "123456";
        when(memberService.validateMember(userId)).thenReturn(true);
        
        // when & then
        mockMvc.perform(get("/api/v1/member/validate")
                        .header("X-USER-ID", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200))
                .andExpect(jsonPath("$.message").value("OK"))
                .andExpect(jsonPath("$.data").value(true));
    }
    
    @Test
    @DisplayName("X-USER-ID 헤더가 없는 경우 false 반환")
    void validateMember_WithoutUserId_ReturnsFalse() throws Exception {
        // given
        when(memberService.validateMember(null)).thenReturn(false);
        
        // when & then
        mockMvc.perform(get("/api/v1/member/validate"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200))
                .andExpect(jsonPath("$.message").value("OK"))
                .andExpect(jsonPath("$.data").value(false));
    }
    
    @Test
    @DisplayName("빈 X-USER-ID 헤더인 경우 false 반환")
    void validateMember_WithEmptyUserId_ReturnsFalse() throws Exception {
        // given
        when(memberService.validateMember("")).thenReturn(false);
        
        // when & then
        mockMvc.perform(get("/api/v1/member/validate")
                        .header("X-USER-ID", ""))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200))
                .andExpect(jsonPath("$.message").value("OK"))
                .andExpect(jsonPath("$.data").value(false));
    }
    
    @Test
    @DisplayName("서비스에서 SimulatedFailureException 발생 시 500 에러 반환")
    void validateMember_WhenServiceThrowsSimulatedFailureException_Returns500() throws Exception {
        // given
        when(memberService.validateMember(anyString()))
                .thenThrow(new SimulatedFailureException("Internal Server Error"));
        
        // when & then
        mockMvc.perform(get("/api/v1/member/validate")
                        .header("X-USER-ID", "123456"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.status").value(500))
                .andExpect(jsonPath("$.message").value("Internal Server Error"))
                .andExpect(jsonPath("$.data").doesNotExist());
    }
} 