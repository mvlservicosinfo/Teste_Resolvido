package com.example.urlshortener.application.service;

import com.example.urlshortener.application.port.out.ShortUrlEventPublisher;
import com.example.urlshortener.application.port.out.ShortUrlRepository;
import com.example.urlshortener.domain.model.ShortUrl;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ShortUrlServiceTest {

    @Test
    void shouldGenerateAndPersistShortUrl() {
        InMemoryRepository repository = new InMemoryRepository();
        ShortUrlService service = new ShortUrlService(repository, shortUrl -> {});

        ShortUrl result = service.create("https://example.com");

        assertNotNull(result.getCode());
        assertEquals("https://example.com", result.getOriginalUrl());
        assertEquals(1, repository.count);
    }

    @Test
    void shouldSerializeGeneration() throws Exception {
        final AtomicInteger concurrent = new AtomicInteger();
        final AtomicInteger maxConcurrent = new AtomicInteger();

        ShortUrlRepository repository = new InMemoryRepository();
        ShortUrlEventPublisher publisher = shortUrl -> {
            int active = concurrent.incrementAndGet();
            maxConcurrent.updateAndGet(old -> Math.max(old, active));
            try {
                Thread.sleep(20L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                concurrent.decrementAndGet();
            }
        };

        ShortUrlService service = new ShortUrlService(repository, publisher);
        CountDownLatch start = new CountDownLatch(1);
        Thread t1 = new Thread(() -> run(start, service));
        Thread t2 = new Thread(() -> run(start, service));

        t1.start();
        t2.start();
        start.countDown();
        t1.join();
        t2.join();

        assertEquals(1, maxConcurrent.get());
    }

    private void run(CountDownLatch start, ShortUrlService service) {
        try {
            start.await();
            service.create("https://example.com");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    static class InMemoryRepository implements ShortUrlRepository {
        int count;

        public synchronized ShortUrl save(ShortUrl shortUrl) {
            count++;
            return shortUrl;
        }

        public Optional<ShortUrl> findByCode(String code) {
            return Optional.empty();
        }
    }
}
