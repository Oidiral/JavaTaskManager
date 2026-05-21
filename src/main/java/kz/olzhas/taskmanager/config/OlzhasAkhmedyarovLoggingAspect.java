package kz.olzhas.taskmanager.config;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class OlzhasAkhmedyarovLoggingAspect {
    @Around("execution(* kz.olzhas.taskmanager.controller.*.*(..))")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        log.info("Request to: {}", joinPoint.getSignature().toShortString());
        long start = System.currentTimeMillis();
        try {
            Object result = joinPoint.proceed();
            log.info("Response from: {} in {}ms", joinPoint.getSignature().toShortString(), System.currentTimeMillis() - start);
            return result;
        } catch (Exception e) {
            log.error("Error in: {} - {}", joinPoint.getSignature().toShortString(), e.getMessage());
            throw e;
        }
    }
}
