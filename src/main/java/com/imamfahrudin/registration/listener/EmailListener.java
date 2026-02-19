package com.imamfahrudin.registration.listener;

import com.imamfahrudin.registration.event.UserRegisteredEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class EmailListener {

    @EventListener
    public void handleUserRegistration(UserRegisteredEvent event) {
        log.info(">> EMAIL SERVICE: Sending welcome email to {}", event.getUser().getEmail());
        // simulate delay
        try {
            Thread.sleep(1000);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
    }
}
