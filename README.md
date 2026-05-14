# spider-consumer-demo

GitHub Packages에 배포된 [spider-framework](https://github.com/spider-organization/spider-framework) 모듈을 외부 소비자 입장에서 가져와 빌드/실행이 성공하는지 검증하는 예제 애플리케이션이다.

## 사전 준비: GitHub PAT 발급

GitHub Packages의 Maven 레포지토리는 공개 패키지라도 인증을 요구한다. PAT(Personal Access Token)을 발급받아야 한다.

1. GitHub 우상단 프로필 → Settings → Developer settings → Personal access tokens → **Tokens (classic)** → Generate new token (classic)
2. Scopes:
   - `read:packages` (필수)
   - `repo` (spider-framework 레포가 private인 경우 필요)
3. 발급된 토큰 문자열을 안전한 곳에 복사한다.

## 자격증명 설정

다음 두 가지 방식 중 하나를 사용한다. 어느 쪽이든 PAT은 절대 이 프로젝트의 코드 저장소에 커밋하지 않는다.

### 방식 A: Gradle property에 영구 저장 (권장)

`~/.gradle/gradle.properties` (Windows: `%USERPROFILE%\.gradle\gradle.properties`)에 다음을 추가한다.

```properties
gpr.user=<github-username>
gpr.key=<personal-access-token>
```

한 번 저장하면 이후 빌드 시 별도 설정 없이 인증된다.

### 방식 B: 환경변수 (일회성)

PowerShell:

```powershell
$env:GITHUB_ACTOR = "<github-username>"
$env:GITHUB_TOKEN = "<personal-access-token>"
```

bash:

```bash
export GITHUB_ACTOR=<github-username>
export GITHUB_TOKEN=<personal-access-token>
```

## 패키지 import 흐름

이 프로젝트가 spider-framework 모듈을 어떻게 끌어오는지 요약하면 다음과 같다.

1. **`build.gradle`의 `repositories` 블록**에 GitHub Packages Maven 레포지토리를 등록한다.
   URL 형식: `https://maven.pkg.github.com/<org-or-user>/<repo>`
2. **`build.gradle`의 `dependencies` 블록**에서 `spider-bom`을 platform 의존성으로 적용해 버전을 중앙 관리한다.
3. 개별 라이브러리(`spider-core` 등)는 **버전을 명시하지 않고** 선언한다. BOM이 결정한 버전이 자동 적용된다.
4. 새 버전이 배포되면 `gradle.properties`의 `spiderVersion` 한 줄만 올린다. 모든 spider 모듈이 동일 버전으로 갱신된다(lockstep).

소비자 코드에서 사용 예시는 `src/main/java/com/example/consumerdemo/ConsumerDemoApplication.java`를 참고한다.

## 빌드 및 실행

```powershell
./gradlew build
./gradlew bootRun
```

`http://localhost:8090/` 접속 시 다음과 같은 응답이 보이면 spider-core jar이 런타임 클래스패스에 정상 적용된 것이다.

```
spider-consumer-demo is running | Hello from spider-core
```

## spider-framework 버전 올리기

신규 버전이 GitHub Packages에 배포되면 `gradle.properties`의 다음 한 줄만 수정한다.

```properties
spiderVersion=<new-version>
```

이후 `./gradlew build --refresh-dependencies`로 새 버전을 끌어와 검증한다.
