package com.example.day31springbootnew.annotation;

import java.lang.annotation.*;

@Target(ElementType.METHOD)      // 只能加在方法上
@Retention(RetentionPolicy.RUNTIME)  // 运行时可见（拦截器要读）
public @interface RequireRole {
    String value();   // 要求的角色，如 "boss"
}