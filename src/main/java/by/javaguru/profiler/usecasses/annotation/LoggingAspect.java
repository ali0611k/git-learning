package by.javaguru.profiler.usecasses.annotation;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class LoggingAspect {
    //@Pointcut("execution()")
    @Pointcut("@annotation(by.javaguru.profiler.usecases.annotation.Log)")
    public void selectLogMethods(){

    }
}
