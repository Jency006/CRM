package com.investorhub.integration;

public record NotificationResult(
    boolean success,
    String provider,
    String providerMessageId,
    String errorMessage
) {
    public static NotificationResult success(String provider, String providerMessageId) {
        return new NotificationResult(true, provider, providerMessageId, null);
    }

    public static NotificationResult failure(String provider, String errorMessage) {
        return new NotificationResult(false, provider, null, errorMessage);
    }
}
