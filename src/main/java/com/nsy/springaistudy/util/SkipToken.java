package com.nsy.springaistudy.util;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @author littercheng
 * @Description TODO
 * @Date 2025/7/22 14:35
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface SkipToken {
    boolean value() default true;
}
