package com.example.demo.config;

import com.example.demo.integrations.CreditCardCoreIntegration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
//import org.springframework.core.env.Environment;

//@Configuration
//public class CreditCardCoreRestClientConfiguration {
////    @Value("${creditcard_core.base_url}")
////    private String baseUrl;
////    @Value("${creditcard_core.organization_id}")
////    private String organizationId;
//
//    @Bean
//    public CreditCardCoreIntegration create() {
////        System.out.println(this.baseUrl);
////        System.out.println(this.organizationId);
////        System.out.println("ASDoiuasdhiuadsiuhdas");
//        return new CreditCardCoreIntegration(this.baseUrl, this.organizationId);
//    }
//}
