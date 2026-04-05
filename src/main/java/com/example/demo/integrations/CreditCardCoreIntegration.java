package com.example.demo.integrations;


import com.example.demo.customer.Customer;
import com.example.demo.services.dtos.Address;
import com.example.demo.services.dtos.CreateCustomerCreditCardDTO;
import com.example.demo.services.dtos.CustomerCreatedDTO;
import com.example.demo.services.dtos.WrappableData;
import io.opentelemetry.instrumentation.annotations.WithSpan;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.restclient.autoconfigure.RestClientBuilderConfigurer;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClient;
import org.springframework.web.service.annotation.HttpExchange;

@RequiredArgsConstructor
@Service
public class CreditCardCoreIntegration {
    @Value("${creditcard_core.base_url}")
    private String baseUrl;
    @Value("${creditcard_core.organization_id}")
    private String organizationId;
    //    @Autowired
//    private RestClientBuilderConfigurer restClientBuilderConfigurer;
//    private RestClient restClient;


//    public CreditCardCoreIntegration(String baseUrl, String organizationId) {
//        this.restClient = ;
//    }

    @WithSpan
    public void createCustomer(Customer customer) {
        Address address = new Address("Rua das Flores", "100", "São Paulo", "SP", "01234-567", "Centro", "BRA");
        CreateCustomerCreditCardDTO createCustomerPayload = new CreateCustomerCreditCardDTO(String.valueOf(customer.getId()), customer.getName(), customer.getName(), "CPF", "BRA", "M", customer.getDocumentNumber(), "teste" +customer.getId()+"@example.com", "55629918231232", "1990-01-15", address);
//        System.out.println(this.restClient);
//        WrappableData<CustomerCreatedDTO> response = ;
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
                .toEntity(new ParameterizedTypeReference<>() {
                });

        System.out.println(customerCreatedDTO.getBody().toString());
    }
}
