package com.example.demo.services.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.boot.jackson.JacksonComponent;

//@JacksonComponent
public record CreateCustomerCreditCardDTO(
        @JsonProperty("user_external_id") String userExternalId,
        @JsonProperty("first_name") String firstName,
        @JsonProperty("last_name") String lastName,
        @JsonProperty("document_type") String documentType,
        @JsonProperty("country") String country,
        @JsonProperty("gender")String gender,
        @JsonProperty("document_number") String documentNumber,
        @JsonProperty("email") String email,
        @JsonProperty("phone") String phone,
        @JsonProperty("birth_date") String birthDate,
        @JsonProperty("address") Address address
) {
}
