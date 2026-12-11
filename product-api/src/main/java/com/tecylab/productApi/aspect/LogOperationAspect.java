package com.tecylab.productApi.aspect;

import com.tecylab.productApi.annotation.LogOperation;
import com.tecylab.productApi.model.OperationLog;
import com.tecylab.productApi.repository.OperationLogRepository;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class LogOperationAspect{

    private final OperationLogRepository operationLogRepository;

    @Around("@annotation(logOperation)")
    public Object logOperation(ProceedingJoinPoint joinPoint, LogOperation logOperation) throws Throwable {

        Object result = joinPoint.proceed();

        String description = resolveDescription(logOperation.description(), joinPoint, result);

        operationLogRepository.save(
                OperationLog.builder()
                .operation(logOperation.operationType().toString())
                .description(description)
                .timestamp(java.time.LocalDateTime.now())
                .build());

        return result;
    }

    private String resolveDescription(
            String expression,
            ProceedingJoinPoint joinPoint,
            Object result) {

        if(expression == null || expression.isEmpty()) {
            return joinPoint.getSignature().getName();
        }

        if(expression.contains("#id")) {
            Object[] args = joinPoint.getArgs();

            if(args.length>0 && args[0] instanceof Long id) {
                expression = expression.replace("#id", id.toString());
            }

        }

        if(expression.contains("#quantity")) {

            try {
                var method = result.getClass().getMethod("quantity");
                Object quantity = method.invoke(result);
                expression = expression.replace("#quantity", quantity.toString());
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }

        }

        if(expression.contains("#resultID") && result!=null) {

            try {
                var method = result.getClass().getMethod("id");
                Object id = method.invoke(result);
                expression = expression.replace("#resultID", id.toString());
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        }

        return expression;
    }
}
