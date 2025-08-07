package com.ssg.api.member.controller;

import com.ssg.api.member.dto.ResponseDto;
import com.ssg.api.member.service.MemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/member")
@Tag(name = "Member", description = "회원 검증 API")
public class MemberController {

	private final MemberService memberService;

	public MemberController(MemberService memberService) {
		this.memberService = memberService;
	}

	@Operation(
			summary = "회원 검증",
			description = "X-USER-ID 헤더 값 유무에 따라 true/false를 반환합니다. 10% 확률로 500 에러가 발생할 수 있습니다."
	)
	@ApiResponses(value = {
			@ApiResponse(
					responseCode = "200",
					description = "검증 성공",
					content = @Content(schema = @Schema(implementation = ResponseDto.class))
			),
			@ApiResponse(
					responseCode = "500",
					description = "내부 서버 오류 (10% 확률)",
					content = @Content(schema = @Schema(implementation = ResponseDto.class))
			)
	})
	@GetMapping("/validate")
	public ResponseEntity<ResponseDto<Boolean>> validateMember(
			@Parameter(description = "사용자 ID", example = "123456")
			@RequestHeader(value = "X-USER-ID", required = false) String userId
	) {

		log.info("회원 검증 API 호출 - X-USER-ID: {}", userId);

		boolean isValid = memberService.validateMember(userId);
		ResponseDto<Boolean> response = ResponseDto.success(isValid);

		log.info("회원 검증 API 성공 - 결과: {}", isValid);
		return ResponseEntity.ok(response);
	}
} 