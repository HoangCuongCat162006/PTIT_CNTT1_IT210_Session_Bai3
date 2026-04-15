package org.example.bai3;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = MultipleOfTenThousandValidator.class)
public @interface MultipleOfTenThousand {

    String message() default "Số tiền rút phải từ 50.000 VNĐ và là bội số của 10.000 VNĐ";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}