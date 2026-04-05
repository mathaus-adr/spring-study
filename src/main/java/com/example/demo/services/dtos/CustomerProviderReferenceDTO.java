package com.example.demo.services.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.ToString;


public record CustomerProviderReferenceDTO(@JsonProperty("provider") String provider,
                                           @JsonProperty("provider_user_id") String provider_user_id) {

}
