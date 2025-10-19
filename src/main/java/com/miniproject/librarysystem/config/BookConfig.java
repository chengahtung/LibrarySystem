package com.miniproject.librarysystem.config;

import com.miniproject.librarysystem.model.Book;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Configuration
public class BookConfig {

    @Bean
    public Map<Long, Book> bookStore() {
        return new ConcurrentHashMap<>();
    }

    @Bean
    public AtomicLong idGenerator() {
        return new AtomicLong();
    }
}