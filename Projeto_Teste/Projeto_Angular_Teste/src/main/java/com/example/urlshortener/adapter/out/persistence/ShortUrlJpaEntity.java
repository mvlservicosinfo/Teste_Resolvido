package com.example.urlshortener.adapter.out.persistence;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "short_urls")
public class ShortUrlJpaEntity {

    @Id
    @Column(length = 32, nullable = false)
    private String code;

    @Column(name = "original_url", nullable = false, length = 2048)
    private String originalUrl;

    protected ShortUrlJpaEntity() {
    }

    public ShortUrlJpaEntity(String code, String originalUrl) {
        this.code = code;
        this.originalUrl = originalUrl;
    }

    public String getCode() { return code; }
    public String getOriginalUrl() { return originalUrl; }
}
