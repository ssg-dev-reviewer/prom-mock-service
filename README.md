# SSG 프로모션 과제용 Mock Service

SSG 프로모션 과제용 Mock Service에서 제공하는 회원 정보 검증 API 입니다.

## 개요
- **헤더의 X-USER-ID 입력 여부**를 체크하여 true/false를 반환합니다.
- **일정 확률(기본 10%)로 500 에러**가 발생하도록 장애 상황을 시뮬레이션합니다.
- **application.yml**에서 장애 확률을 조정할 수 있습니다.
- **Swagger UI**를 통한 API 문서 자동화가 지원됩니다.

## 기술 스택
- **Spring Boot**: 3.2.12
- **Java**: 21
- **Gradle**: 8.x
- **JUnit 5**: 테스트
- **springdoc-openapi**: OAS 3 기반 Swagger 문서화

## 프로젝트 구조
```
src/
├── main/
│   ├── java/com/ssg/api/member/
│   │   ├── MemberApplication.java          # 메인 애플리케이션
│   │   ├── controller/
│   │   │   └── MemberController.java       # API 컨트롤러
│   │   ├── service/
│   │   │   └── MemberService.java          # 비즈니스 로직
│   │   ├── dto/
│   │   │   └── ResponseDto.java            # 응답 DTO
│   │   └── exception/
│   │       └── GlobalExceptionHandler.java # 전역 예외 처리
│   │       └── SimulatedFailureException.java # 장애 시뮬레이션 예외
│   └── resources/
│       └── application.properties          # 설정 파일
└── test/
    └── java/com/ssg/api/member/
        ├── controller/
        │   └── MemberControllerTest.java   # 컨트롤러 테스트
        └── service/
            └── MemberServiceTest.java      # 서비스 테스트
```

## 실행 방법

### 1. 직접 실행
```bash
./gradlew clean bootRun
```

### 2. 빌드 후 실행
```bash
./gradlew clean bootJar
java -jar build/libs/ssg-prom-mock-service-0.0.1-SNAPSHOT.jar
```

## 환경설정
- 장애 시뮬레이션 확률(%)은 `src/main/resources/application.properties`에서 조정할 수 있습니다.
```properties
member.simulate-failure-rate=10  # 0~100 사이 값으로 조정
```

## API 명세

### 회원 검증 API
- **Endpoint**: `GET /api/v1/member/validate`
- **Headers**:
  - `X-USER-ID`: (선택) 사용자 ID
  - `Accept`: `application/json`

#### 요청 예시
```
GET /api/v1/member/validate
Host: localhost:9090
X-USER-ID: 123456
Accept: application/json
```

#### 응답 예시
- **정상 응답 (200 OK, X-USER-ID 있음)**
```json
{
  "status": 200,
  "message": "OK",
  "data": true
}
```
- **정상 응답 (200 OK, X-USER-ID 없음/빈값)**
```json
{
  "status": 200,
  "message": "OK",
  "data": false
}
```
- **장애 응답 (500 Internal Server Error, 약 10% 확률)**
```json
{
  "status": 500,
  "message": "Internal Server Error"
}
```

## Swagger(OpenAPI) 문서
- 실행 후 [http://localhost:9090/swagger-ui/index.html](http://localhost:9090/swagger-ui/index.html) 에서 API 명세를 확인할 수 있습니다.
- OpenAPI 3.0.1 스펙을 따르며, 상세한 API 문서와 테스트 기능을 제공합니다.

## 테스트 실행
```bash
./gradlew test
```
- 서비스/컨트롤러 단위 테스트가 포함되어 있습니다.
- 장애 확률(10%)을 고려한 통계적 테스트도 포함되어 있습니다.

이 프로젝트는 SSG 프로모션 서비스 과제용으로 제작되었습니다.