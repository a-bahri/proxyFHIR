package com.example.proxyfhir.controller;

import com.example.proxyfhir.service.PatientSyncService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fhir")
public class FhirController {

    private final PatientSyncService service;

    public FhirController(PatientSyncService service) {
        this.service = service;
    }

    @GetMapping("/sync/patients")
    public ResponseEntity<String> syncPatients() {
        int count = service.syncPatients();
        return ResponseEntity.ok(count + " patients synced successfully.");
    }
}
