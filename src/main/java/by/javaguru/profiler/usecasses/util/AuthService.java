package by.javaguru.profiler.usecasses.util;

import org.springframework.stereotype.Component;

@Component
public class AuthService {
    public String getUsername() {
        return "admin@mail.ru";
    }
}
