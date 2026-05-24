package com.medisync.auth.dto;

import com.medisync.user.UserSummary;

public record AuthResponse(String token, UserSummary user) {
}
