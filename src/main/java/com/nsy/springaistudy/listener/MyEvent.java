package com.nsy.springaistudy.listener;

import org.springframework.context.ApplicationEvent;

/**
 * @author littercheng
 * @Description TODO
 * @Date 2025/7/24 20:08
 */
public class MyEvent extends ApplicationEvent {
    private String message;

    public MyEvent(Object source, String message) {
        super(source);
        this.message = message;
    }

    public MyEvent(Object source) {
        super(source);
    }

    public String getMessage() {
        return message;
    }
}
