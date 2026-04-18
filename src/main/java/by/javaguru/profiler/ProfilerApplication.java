package by.javaguru.profiler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class ProfilerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProfilerApplication.class, args);
    }

}
