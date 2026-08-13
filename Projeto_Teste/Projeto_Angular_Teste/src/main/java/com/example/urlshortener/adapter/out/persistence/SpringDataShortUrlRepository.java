package com.example.urlshortener.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataShortUrlRepository extends JpaRepository<ShortUrlJpaEntity, String> {
}
