package com.example.demo.integrations.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CustomerCreatedDTO(
        @JsonProperty("user_external_id") String userExternalId,
        @JsonProperty("status") String status,
        @JsonProperty("provider_reference") CustomerProviderReferenceDTO providerReferenceDTO
) {
}
