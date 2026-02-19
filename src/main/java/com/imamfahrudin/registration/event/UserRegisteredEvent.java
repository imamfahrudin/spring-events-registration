package com.imamfahrudin.registration.event;

import com.imamfahrudin.registration.entity.User;

/**
 * Simple event object that carries the registered User.
 */
public class UserRegisteredEvent {

    private final User user;

    public UserRegisteredEvent(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }
}
