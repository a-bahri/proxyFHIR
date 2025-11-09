package com.example.proxyfhir.config;

import ca.uhn.fhir.context.FhirContext;
import ca.uhn.fhir.rest.client.api.IGenericClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FhirClientConfig {

    @Bean
    public IGenericClient fhirClient() {
        FhirContext ctx = FhirContext.forR4();
        String serverBaseUrl = "http://hapi.fhir.org/baseR4"; // public demo FHIR server
        return ctx.newRestfulGenericClient(serverBaseUrl);
    }
}
