package com.example.urlshortener.adapter.out.persistence;

import com.example.urlshortener.application.port.out.ShortUrlRepository;
import com.example.urlshortener.domain.model.ShortUrl;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class JpaShortUrlRepositoryAdapter implements ShortUrlRepository {

    private final SpringDataShortUrlRepository repository;

    public JpaShortUrlRepositoryAdapter(SpringDataShortUrlRepository repository) {
        this.repository = repository;
    }

    @Override
    public ShortUrl save(ShortUrl shortUrl) {
        ShortUrlJpaEntity saved = repository.save(
                new ShortUrlJpaEntity(shortUrl.getCode(), shortUrl.getOriginalUrl()));
        return new ShortUrl(saved.getCode(), saved.getOriginalUrl());
    }

    @Override
    public Optional<ShortUrl> findByCode(String code) {
        return repository.findById(code)
                .map(entity -> new ShortUrl(entity.getCode(), entity.getOriginalUrl()));
    }
}
