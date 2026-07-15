package com.urlshortener.service;

import com.urlshortener.cache.RedisService;
import com.urlshortener.dto.ShortenRequest;
import com.urlshortener.dto.ShortenResponse;
import com.urlshortener.entity.UrlMapping;
import com.urlshortener.exception.DuplicateAliasException;
import com.urlshortener.exception.ResourceNotFoundException;
import com.urlshortener.repository.UrlRepository;
import com.urlshortener.util.Base62Encoder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UrlServiceImpl implements UrlService {

    private final UrlRepository repository;
    private final RedisService redisService;

    @Override
    public ShortenResponse shortenUrl(ShortenRequest request) {

        validateUrl(request.getUrl());

        var existing = repository.findByLongUrl(request.getUrl());

        if (existing.isPresent()) {

            return new ShortenResponse(
                    existing.get().getShortCode(),
                    "http://localhost:8080/" + existing.get().getShortCode()
            );
        }

        UrlMapping mapping = new UrlMapping();

        mapping.setLongUrl(request.getUrl());
        mapping.setCreatedAt(LocalDateTime.now());

        if (request.getCustomAlias() != null &&
                !request.getCustomAlias().isBlank()) {

            if (repository.existsByCustomAlias(request.getCustomAlias())) {
                throw new DuplicateAliasException("Alias already exists.");
            }

            mapping.setShortCode(request.getCustomAlias());
            mapping.setCustomAlias(request.getCustomAlias());

        } else {

            // First save to get ID
            mapping.setShortCode("temp");
            mapping = repository.save(mapping);

            String code = Base62Encoder.encode(mapping.getId());

            mapping.setShortCode(code);

            repository.save(mapping);
        }

        redisService.save(mapping.getShortCode(), mapping.getLongUrl());

        return new ShortenResponse(
                mapping.getShortCode(),
                "http://localhost:8080/" + mapping.getShortCode()
        );
    }

    @Override
    public String getOriginalUrl(String code) {

        if (redisService.exists(code)) {
            return redisService.get(code);
        }

        UrlMapping mapping = repository.findByShortCode(code)
                .orElseThrow(() ->
                        new ResourceNotFoundException("URL not found"));

        redisService.save(code, mapping.getLongUrl());

        return mapping.getLongUrl();
    }

    private void validateUrl(String url) {

        try {

            URI uri = new URI(url);

            if (uri.getScheme() == null || uri.getHost() == null)
                throw new RuntimeException();

        } catch (Exception e) {

            throw new IllegalArgumentException("Invalid URL");

        }
    }

}