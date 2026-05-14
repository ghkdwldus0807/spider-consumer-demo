package com.example.consumerdemo;

/*
 * SpiderCore는 GitHub Packages에 배포된 com.spiderframework:spider-core jar에서 가져온 클래스이다.
 * 이 import가 컴파일되고 런타임에 호출이 성공한다는 사실 자체가
 * "외부 레포에 배포된 라이브러리가 소비자 애플리케이션에 정상 적용되었다"는 검증 결과가 된다.
 */
import com.spiderframework.core.SpiderCore;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class ConsumerDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConsumerDemoApplication.class, args);
    }

    @RestController
    static class HealthController {
        @GetMapping("/")
        String hello() {
            return "spider-consumer-demo is running | " + SpiderCore.greeting();
        }
    }
}
