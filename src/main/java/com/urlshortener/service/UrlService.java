package com.urlshortener.service;

import com.urlshortener.dto.ShortenRequest;
import com.urlshortener.dto.ShortenResponse;

public interface UrlService {

    ShortenResponse shortenUrl(ShortenRequest request);

    String getOriginalUrl(String code);

}