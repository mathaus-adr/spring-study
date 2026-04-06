package com.example.demo.integrations.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

public record WrappableData<T>(
        @JsonProperty("data") T data
) { }
