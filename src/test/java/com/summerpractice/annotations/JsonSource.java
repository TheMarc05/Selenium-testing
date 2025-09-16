package com.summerpractice.annotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface JsonSource {
    String file();   // JSON file name in resources
    String id();     // which entry to pick
    Class<?> type(); // POJO type (e.g., Credentials.class)
}