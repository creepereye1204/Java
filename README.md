# Spring Boot 게시판 API

이 프로젝트는 Spring Boot를 사용하여 구현된 간단한 RESTful 게시판 API입니다.

## 기술 스택

- Java 17
- Spring Boot 3.4.0
- Gradle
- Spring Data JPA
- H2 In-memory Database
- Lombok
- SpringDoc OpenAPI (Swagger UI)

## 사용법 (Makefile)

이 프로젝트는 `Makefile`을 포함하여 일반적인 작업을 간소화합니다.

- **`make build`**: 애플리케이션을 빌드합니다.
- **`make run`**: 애플리케이션을 빌드하고 백그라운드에서 실행합니다. (`app.log` 파일에 로그 저장)
- **`make stop`**: 백그라운드에서 실행중인 애플리케이션을 중지합니다.
- **`make clean`**: 빌드 결과물을 삭제합니다.
- **`make test`**: `k6`를 사용하여 성능 테스트를 실행합니다.
- **`make help`**: 사용 가능한 모든 명령어를 표시합니다.

### 애플리케이션 실행

```bash
make run
```

애플리케이션이 실행되면 다음 URL에서 API 문서를 확인할 수 있습니다.

- **Swagger UI**: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- **H2 Console**: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
    - JDBC URL: `jdbc:h2:mem:testdb`
    - User Name: `sa`
    - Password: (비워두기)

### 성능 테스트 (간단)

`k6`가 로컬에 설치되어 있는 경우, 간단한 부하 테스트를 실행할 수 있습니다.

```bash
make test
```

### 성능 테스트 시각화 (Docker 사용)

`k6` 테스트 결과를 실시간으로 시각화하기 위해 InfluxDB와 Grafana를 사용하는 고급 워크플로우입니다. 이 방법을 사용하려면 시스템에 `Docker`와 `Docker Compose`가 설치되어 있어야 합니다.

**1. 인프라 실행**

다음 명령어로 InfluxDB와 Grafana 컨테이너를 시작합니다.

```bash
make infra-up
```

**2. 테스트 실행**

애플리케이션이 실행 중인 상태(`make run`)에서 다음 명령어를 실행하여 `k6` 테스트를 수행하고 결과를 InfluxDB에 저장합니다.

```bash
make test-visual
```

**3. Grafana 대시보드 확인**

웹 브라우저에서 [http://localhost:3000](http://localhost:3000)으로 접속하여 Grafana 대시보드를 엽니다. `k6` 테스트 결과가 실시간으로 시각화되어 나타납니다.

**4. 인프라 종료**

테스트가 끝나면 다음 명령어로 관련 컨테이너를 모두 중지하고 삭제합니다.

```bash
make infra-down
```


