# 🚀 Data Pipeline Study: API to MySQL ETL

본 프로젝트는 외부 API의 원천 데이터를 수집하여 내부 RDB(MySQL)에 적재하는 기초적인 **ETL 파이프라인**을 구축하는 것을 목표로 합니다.

## 🛠 Tech Stack
- **Language**: Java 17
- **Framework**: Spring Boot 3.4.2
- **Database**: MySQL 9.6.0 (Homebrew)
- **ORM**: Spring Data JPA
- **Library**: Lombok, RestTemplate

## 🏗 System Architecture (ETL Flow)
인프라나 복잡한 툴 없이 **Spring Boot** 환경 내에서 데이터 흐름을 계층적으로 분리하여 구현했습니다.

1. **Extract (수집)**: `RestTemplate`을 사용해 JSONPlaceholder API의 원본 데이터를 호출.
2. **Transform (변환)**: 수집된 JSON 데이터를 `@Entity` 규격(`Event.java`)에 맞춰 가공.
3. **Load (적재)**: `JpaRepository`를 통해 MySQL 데이터베이스에 자동 저장.

## 📂 Directory Structure
- `entity/`: 데이터베이스 테이블과 매핑되는 객체 정의
- `repository/`: DB I/O 처리를 위한 인터페이스 (JPA 활용)
- `service/`: 외부 API 호출 및 데이터 가공 로직 (Business Logic)
- `DataPipelineApplication`: 애플리케이션 시작과 동시에 수집 프로세스를 실행하는 `CommandLineRunner` 포함

## 💡 주요 학습 포인트 및 트러블슈팅
### 1. 데이터 파이프라인 자동화
단순한 DB 연결을 넘어, 애플리케이션 실행 시점에 자동으로 외부 데이터를 동기화하는 자동화 로직을 구현했습니다.

### 2. Annotation Processors (Lombok)
`@Getter`, `@Setter` 등 어노테이션 기반의 코드 생산성 향상 도구를 프로젝트 환경에 설정하고 적용하는 과정을 경험했습니다.
