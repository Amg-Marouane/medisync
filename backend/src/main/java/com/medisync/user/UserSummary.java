package com.medisync.user;

import java.util.Set;

public record UserSummary(Long id, String fullName, String email, Set<Role> roles, boolean enabled) {
    public static UserSummary from(User user) {
        return new UserSummary(user.getId(), user.getFullName(), user.getEmail(), user.getRoles(), user.isEnabled());
    }
}
