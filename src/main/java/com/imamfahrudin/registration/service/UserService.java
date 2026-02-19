package com.imamfahrudin.registration.service;

import com.imamfahrudin.registration.entity.User;
import com.imamfahrudin.registration.event.UserRegisteredEvent;
import com.imamfahrudin.registration.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final UserRepository userRepository;
    private final ApplicationEventPublisher publisher;

    /**
     * Save user (core logic) and publish an event for side-effects (email/admin).
     * IMPORTANT: this method must not perform email or admin notification directly.
     */
    public void registerUser(User user) {
        User saved = userRepository.save(user);
        log.info("User saved to DB. id={}", saved.getId());
        publisher.publishEvent(new UserRegisteredEvent(saved));
    }
}
