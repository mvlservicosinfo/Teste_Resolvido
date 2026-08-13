package com.example.urlshortener.domain.model;

import java.util.Objects;

public final class ShortUrl {
    private final String code;
    private final String originalUrl;

    public ShortUrl(String code, String originalUrl) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("code must not be empty");
        }
        if (originalUrl == null || originalUrl.trim().isEmpty()) {
            throw new IllegalArgumentException("originalUrl must not be empty");
        }
        this.code = code;
        this.originalUrl = originalUrl;
    }

    public String getCode() {
        return code;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ShortUrl)) return false;
        ShortUrl shortUrl = (ShortUrl) o;
        return code.equals(shortUrl.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}
