package com.tecylab.productApi.annotation;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface LogOperation {

    String description() default "";

    OperationType operationType() default OperationType.READ;

    enum OperationType {
        CREATE,
        READ,
        UPDATE,
        DELETE
    }

}
