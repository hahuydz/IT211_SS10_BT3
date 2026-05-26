package re.bt3.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.*;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around(
            "execution(* re.bt3.service.InventoryService.*(..))"
    )
    public Object measurePerformance(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {

        long start = System.currentTimeMillis();

        try {

            Object result = joinPoint.proceed();

            long executionTime =
                    System.currentTimeMillis() - start;

            log.info(
                    "Hàm {} chạy mất {} ms",
                    joinPoint.getSignature().getName(),
                    executionTime
            );

            if (executionTime > 500) {

                log.warn(
                        "[Performance Alert] Hàm {} quá chậm ({} ms)",
                        joinPoint.getSignature().getName(),
                        executionTime
                );
            }

            return result;

        } catch (Exception e) {

            log.warn(
                    "Exception tại method {} : {}",
                    joinPoint.getSignature().getName(),
                    e.getMessage()
            );

            throw e;
        }
    }
}
