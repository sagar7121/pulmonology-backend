package com.pulmo.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pulmo.backend.entity.Patient;
import com.pulmo.backend.repository.PatientRepository;

@Service
public class TriageService {

    @Autowired
    private PatientRepository patientRepository;

    public String assessSeverity(Patient patient) {

        patientRepository.save(patient);

        if (patient.getSpo2() < 90 || patient.getRespiratoryRate() > 30) {
            return "SEVERE";
        } else if (patient.getSpo2() <= 94) {
            return "MODERATE";
        } else {
            return "MILD";
        }
    }

    // ✅ NEW METHOD
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }
}
