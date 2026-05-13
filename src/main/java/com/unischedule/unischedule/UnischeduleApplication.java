package com.unischedule.unischedule;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class UnischeduleApplication {

    public static void main(String[] args) {
        SpringApplication.run(UnischeduleApplication.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() {
        System.out.println("\n✅ Приложение запущено!");
        System.out.println("👉 Откройте в браузере: http://localhost:8082\n");
    }
}