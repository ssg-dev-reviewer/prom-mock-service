package com.ssg.api.member.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Member Validation API")
                        .description("회원 정보 검증 API")
                        .version("1.0.0"))
                .servers(List.of(
                        new Server().url("http://localhost:9090").description("Local Development Server")
                ));
    }
} 