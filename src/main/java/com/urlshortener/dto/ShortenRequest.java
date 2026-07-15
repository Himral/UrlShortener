package com.urlshortener.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ShortenRequest {

    @NotBlank(message = "URL cannot be empty")
    private String url;

    private String customAlias;

}