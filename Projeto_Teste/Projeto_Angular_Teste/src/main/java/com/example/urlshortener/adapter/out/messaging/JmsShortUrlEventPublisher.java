package com.example.urlshortener.adapter.out.messaging;

import com.example.urlshortener.application.port.out.ShortUrlEventPublisher;
import com.example.urlshortener.domain.model.ShortUrl;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class JmsShortUrlEventPublisher implements ShortUrlEventPublisher {

    private final JmsTemplate jmsTemplate;

    public JmsShortUrlEventPublisher(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    @Override
    public void publishCreated(ShortUrl shortUrl) {
        Map<String, String> event = new HashMap<String, String>();
        event.put("event", "SHORT_URL_CREATED");
        event.put("code", shortUrl.getCode());
        event.put("originalUrl", shortUrl.getOriginalUrl());

        jmsTemplate.convertAndSend("short-url-created", event);
    }
}
