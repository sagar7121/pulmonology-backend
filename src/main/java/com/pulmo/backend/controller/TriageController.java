package com.pulmo.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pulmo.backend.entity.Patient;
import com.pulmo.backend.service.TriageService;

@RestController
@RequestMapping("/api/triage")
public class TriageController {

    @Autowired
    private TriageService triageService;

    @PostMapping
    public String triagePatient(@RequestBody Patient patient) {
        return triageService.assessSeverity(patient);
    }

    // ✅ NEW API
    @GetMapping("/patients")
    public List<Patient> getAllPatients() {
        return triageService.getAllPatients();
    }
}
