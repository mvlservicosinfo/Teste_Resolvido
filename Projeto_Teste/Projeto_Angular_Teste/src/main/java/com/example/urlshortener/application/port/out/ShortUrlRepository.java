package com.example.urlshortener.application.port.out;

import com.example.urlshortener.domain.model.ShortUrl;

import java.util.Optional;

public interface ShortUrlRepository {
    ShortUrl save(ShortUrl shortUrl);
    Optional<ShortUrl> findByCode(String code);
}
