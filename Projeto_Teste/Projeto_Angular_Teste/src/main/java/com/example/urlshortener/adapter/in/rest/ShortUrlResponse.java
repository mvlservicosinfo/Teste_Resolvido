package com.example.urlshortener.adapter.in.rest;

import com.example.urlshortener.domain.model.ShortUrl;

public class ShortUrlResponse {
    private String code;
    private String shortUrl;
    private String originalUrl;

    public static ShortUrlResponse from(ShortUrl source) {
        ShortUrlResponse response = new ShortUrlResponse();
        response.code = source.getCode();
        response.shortUrl = "http://localhost:8080/api/short-urls/" + source.getCode();
        response.originalUrl = source.getOriginalUrl();
        return response;
    }

    public String getCode() { return code; }
    public String getShortUrl() { return shortUrl; }
    public String getOriginalUrl() { return originalUrl; }
}
