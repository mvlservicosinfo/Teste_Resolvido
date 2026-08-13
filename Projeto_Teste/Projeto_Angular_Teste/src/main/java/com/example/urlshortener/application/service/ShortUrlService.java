package com.example.urlshortener.application.service;

import com.example.urlshortener.application.port.in.CreateShortUrlUseCase;
import com.example.urlshortener.application.port.out.ShortUrlEventPublisher;
import com.example.urlshortener.application.port.out.ShortUrlRepository;
import com.example.urlshortener.domain.model.ShortUrl;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;

@Service
public class ShortUrlService implements CreateShortUrlUseCase {

    private static final char[] ALPHABET =
            "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    private final ShortUrlRepository repository;
    private final ShortUrlEventPublisher eventPublisher;
    private final SecureRandom random = new SecureRandom();

    public ShortUrlService(ShortUrlRepository repository,
                            ShortUrlEventPublisher eventPublisher) {
        this.repository = repository;
        this.eventPublisher = eventPublisher;
    }

    /**
     * O requisito exige que o motor processe somente uma requisição por vez.
     * O método synchronized serializa a geração de códigos dentro desta instância.
     */
    @Override
    public synchronized ShortUrl create(String originalUrl) {
        validateUrl(originalUrl);

        String code;
        do {
            code = generateCode(7);
        } while (repository.findByCode(code).isPresent());

        ShortUrl shortUrl = new ShortUrl(code, originalUrl);
        ShortUrl saved = repository.save(shortUrl);
        eventPublisher.publishCreated(saved);
        return saved;
    }

    private String generateCode(int length) {
        StringBuilder result = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            result.append(ALPHABET[random.nextInt(ALPHABET.length)]);
        }
        return result.toString();
    }

    private void validateUrl(String url) {
        if (url == null || !(url.startsWith("http://") || url.startsWith("https://"))) {
            throw new IllegalArgumentException("URL must start with http:// or https://");
        }
    }
}
