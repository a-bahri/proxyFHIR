package com.example.proxyfhir.service;

import ca.uhn.fhir.rest.client.api.IGenericClient;
import org.hl7.fhir.r4.model.Bundle;
import org.hl7.fhir.r4.model.Patient;
import org.springframework.stereotype.Service;
import com.example.proxyfhir.repository.PatientRepository;
import com.example.proxyfhir.entity.PatientEntity;

@Service
public class PatientSyncService {

    private final IGenericClient client;
    private final PatientRepository repo;

    public PatientSyncService(IGenericClient client, PatientRepository repo) {
        this.client = client;
        this.repo = repo;
    }

    public int syncPatients() {
        Bundle bundle = client.search()
                .forResource(Patient.class)
                .count(10) // limit for demo
                .returnBundle(Bundle.class)
                .execute();

        int count = 0;
        for (Bundle.BundleEntryComponent entry : bundle.getEntry()) {
            Patient fhirPatient = (Patient) entry.getResource();

            PatientEntity entity = new PatientEntity();
            entity.setFhirId(fhirPatient.getIdElement().getIdPart());
            entity.setName(fhirPatient.getNameFirstRep().getNameAsSingleString());
            entity.setGender(fhirPatient.getGender() != null ? fhirPatient.getGender().toCode() : "unknown");

            repo.save(entity);
            count++;
        }
        return count;
    }
}
