package com.imamfahrudin.registration.listener;

import com.imamfahrudin.registration.event.UserRegisteredEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AdminListener {

    @EventListener
    public void notifyAdmin(UserRegisteredEvent event) {
        log.info(">> ADMIN ALERT: New user registered: {}", event.getUser().getName());
    }
}
