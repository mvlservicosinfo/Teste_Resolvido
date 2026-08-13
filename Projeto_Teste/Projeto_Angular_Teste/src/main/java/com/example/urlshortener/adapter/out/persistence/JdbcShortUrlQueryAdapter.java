package com.example.urlshortener.adapter.out.persistence;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class JdbcShortUrlQueryAdapter {

    private final JdbcTemplate jdbcTemplate;

    public JdbcShortUrlQueryAdapter(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public String findOriginalUrlByCode(String code) {
        return jdbcTemplate.query(
                "select original_url from short_urls where code = ?",
                ps -> ps.setString(1, code),
                rs -> rs.next() ? rs.getString(1) : null
        );
    }
}
