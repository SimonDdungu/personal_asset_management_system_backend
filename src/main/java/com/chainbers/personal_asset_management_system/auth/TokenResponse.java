package com.chainbers.personal_asset_management_system.auth;

public record TokenResponse(
        String accessToken,
        String refreshToken
) {
}
