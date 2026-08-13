package com.example.urlshortener.application.port.out;

import com.example.urlshortener.domain.model.ShortUrl;

public interface ShortUrlEventPublisher {
    void publishCreated(ShortUrl shortUrl);
}
