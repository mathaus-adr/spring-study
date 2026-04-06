package com.example.demo.integrations;


import com.example.demo.customer.Customer;
import com.example.demo.integrations.dtos.Address;
import com.example.demo.integrations.dtos.CreateCustomerCreditCardDTO;
import com.example.demo.integrations.dtos.CustomerCreatedDTO;
import com.example.demo.integrations.dtos.WrappableData;
import io.opentelemetry.instrumentation.annotations.WithSpan;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@RequiredArgsConstructor
@Service
public class CreditCardCoreIntegration {
    @Value("${microservice_integration.base_url}")
    private String baseUrl;
    @Value("${microservice_integration.organization_id}")
    private String organizationId;

    @WithSpan
    public void createCustomer(Customer customer) {
        Address address = new Address("Rua das Flores", "100", "São Paulo", "SP", "01234-567", "Centro", "BRA");
        CreateCustomerCreditCardDTO createCustomerPayload = new CreateCustomerCreditCardDTO(String.valueOf(customer.getId()), customer.getName(), customer.getName(), "CPF", "BRA", "M", customer.getDocumentNumber(), "teste" +customer.getId()+"@example.com", "55629918231232", "1990-01-15", address);

        ResponseEntity<WrappableData<CustomerCreatedDTO>> customerCreatedDTO = RestClient.builder()
                .baseUrl(this.baseUrl)
                .defaultHeader("Organization-Id", this.organizationId)
                .defaultHeader("Card-Type", "national")
                .build()
                .post()
                .uri("/api/v1/customers/")
                .body(createCustomerPayload)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (request, response) -> {
                    System.out.println(response.toString());
                })
                .onStatus(HttpStatusCode::is5xxServerError, (request, response) -> {})
                .toEntity(new ParameterizedTypeReference<>() {});

        System.out.println(customerCreatedDTO.getBody().toString());
    }
}
