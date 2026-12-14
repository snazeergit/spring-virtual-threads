package com.booking.springvirtualthreads.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

@Configuration
public class VirtualThreadExecutorConfig {

    /*
    Executors.newVirtualThreadPerTaskExecutor() creates a new lightweight virtual thread per report task.
    The JVM schedules many virtual threads onto a smaller number of platform threads
     */
    @Bean(name = "virtualThreadExecutor")
    public Executor virtualThreadExecutor() {
        return Executors.newVirtualThreadPerTaskExecutor();
    }
}
