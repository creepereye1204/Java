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

## 아키텍처 다이어그램

### 컴포넌트 다이어그램

![Component Diagram](https://mermaid.ink/img/Z3JhcGggVEQKICAgIHN1YmdyYXBoICJDbGllbnQiCiAgICAgICAgVXNlckNsaWVudFtDbGllbnRdCiAgICBlbmQKCiAgICBzdWJncmFwaCAiQXBwbGljYXRpb24iCiAgICAgICAgQ29udHJvbGxlcltQb3N0Q29udHJvbGxlcl0gLS0+IFNlcnZpY2VbUG9zdFNlcnZpY2VdCiAgICAgICAgU2VydmljZSAtLT4gUmVwb3NpdG9yeVtQb3N0UmVwb3NpdG9yeV0KICAgICAgICBSZXBvc2l0b3J5IC0tPiBEQlsoSDIgRGF0YWJhc2UpXQogICAgZW5kCgogICAgVXNlckNsaWVudCAtLSBIVFRQIFJlcXVlc3QgLS0+IENvbnRyb2xsZXIK)

### `createPost` 시퀀스 다이어그램

![Create Post Sequence Diagram](https://mermaid.ink/img/c2VxdWVuY2VEaWFncmFtCiAgICBwYXJ0aWNpcGFudCBDbGllbnQKICAgIHBhcnRpY2lwYW50IFBvc3RDb250cm9sbGVyCiAgICBwYXJ0aWNpcGFudCBQb3N0U2VydmljZQogICAgcGFydGljaXBhbnQgUG9zdFJlcG9zaXRvcnkKCiAgICBDbGllbnQtPj5Qb3N0Q29udHJvbGxlcjogUE9TVCAvYXBpL3Bvc3RzIChQb3N0UmVxdWVzdER0bykKICAgIFBvc3RDb250cm9sbGVyLT4+UG9zdFNlcnZpY2U6IGNyZWF0ZVBvc3QocmVxdWVzdER0bykKICAgIFBvc3RTZXJ2aWNlLT4+UG9zdFJlcG9zaXRvcnk6IHNhdmUocG9zdCkKICAgIFBvc3RSZXBvc2l0b3J5LS0+PlBvc3RTZXJ2aWNlOiBzYXZlZFBvc3QKICAgIFBvc3RTZXJ2aWNlLS0+PlBvc3RDb250cm9sbGVyOiBQb3N0UmVzcG9uc2VEdG8KICAgIFBvc3RDb250cm9sbGVyLS0+PkNsaWVudDogMjAxIENyZWF0ZWQgKFBvc3RSZXNwb25zZUR0bykK)

### Kubernetes 배포 다이어그램

![Kubernetes Deployment Diagram](https://mermaid.ink/img/Z3JhcGggVEQKICAgIHN1YmdyYXBoICJJbnRlcm5ldCIKICAgICAgICBVc2VyW1VzZXJdCiAgICBlbmQKCiAgICBzdWJncmFwaCAiS3ViZXJuZXRlcyBDbHVzdGVyIgogICAgICAgIExCW0xvYWRCYWxhbmNlciBTZXJ2aWNlXSAtLT4gUG9kMVtQb2Q6IGJ1bGxldGluLWJvYXJkXQogICAgICAgIExCIC0tPiBQb2QyW1BvZDogYnVsbGV0aW4tYm9hcmRdCiAgICAgICAgCiAgICAgICAgc3ViZ3JhcGggIkRlcGxveW1lbnQiCiAgICAgICAgICAgIFBvZDEgLS0+IEFwcENvbnRhaW5lcltDb250YWluZXI6IGJ1bGxldGluLWJvYXJkXQogICAgICAgICAgICBQb2QyIC0tPiBBcHBDb250YWluZXIKICAgICAgICBlbmQKICAgIGVuZAoKICAgIFVzZXIgLS0gSFRUUFMgLS0+IExCCg==)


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

## Kubernetes 배포

애플리케이션을 쿠버네티스에 배포할 수 있습니다.

**1. Docker 이미지 빌드**

다음 명령어를 사용하여 Docker 이미지를 빌드합니다.

```bash
docker build -t your-registry/bulletin-board:latest .
```

`your-registry`를 실제 사용하시는 컨테이너 레지스트리 주소로 변경해주세요.

**2. Docker 이미지 푸시**

빌드한 이미지를 컨테이너 레지스트리에 푸시합니다.

```bash
docker push your-registry/bulletin-board:latest
```

**3. Kubernetes 매니페스트 수정**

`k8s/deployment.yaml` 파일을 열어 `image` 필드를 방금 푸시한 이미지 주소로 수정합니다.

```yaml
      containers:
      - name: bulletin-board
        image: your-registry/bulletin-board:latest # 이 부분을 수정합니다.
        ports:
        - containerPort: 8080
```

**4. Kubernetes에 배포**

다음 명령어를 사용하여 쿠버네티스에 애플리케이션을 배포합니다.

```bash
kubectl apply -f k8s/
```

배포가 완료되면 `kubectl get services` 명령어로 `bulletin-board-service`의 외부 IP를 확인하여 접속할 수 있습니다.

### 로컬 테스트 (Minikube)

Minikube를 사용하는 경우, 이미지를 레지스트리에 푸시할 필요 없이 로컬 이미지를 바로 사용할 수 있습니다.

**1. Minikube Docker 데몬 환경 설정**

```bash
eval $(minikube docker-env)
```

**2. Docker 이미지 빌드**

레지스트리 주소 없이 이미지를 빌드합니다.

```bash
docker build -t bulletin-board:latest .
```

**3. `deployment.yaml` 이미지 설정**

`k8s/deployment.yaml` 파일의 `image`가 `bulletin-board:latest`로 되어 있는지, `imagePullPolicy`가 `IfNotPresent` 또는 `Never`로 설정되어 있는지 확인합니다. (`IfNotPresent`가 기본값입니다.)

**4. 배포**

```bash
kubectl apply -f k8s/
```
