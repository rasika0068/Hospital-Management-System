package hospital.controller;

import hospital.Doctor;
import hospital.Patient;
import hospital.repository.DoctorRepository;
import hospital.repository.PatientRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/billing")
public class BillingController {

    private static final double MEDICINE_CHARGES = 500.0;

    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    public BillingController(
            DoctorRepository doctorRepository,
            PatientRepository patientRepository) {
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    @GetMapping("/{patientId}/{doctorId}")
    public ResponseEntity<?> generateBill(
            @PathVariable int patientId,
            @PathVariable int doctorId) {

        Patient patient = patientRepository.findById(patientId)
                .orElse(null);

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElse(null);

        if (patient == null || doctor == null) {
            return ResponseEntity.badRequest()
                    .body("Invalid patient ID or doctor ID");
        }

        double consultationFee = doctor.getConsultationFee();
        double total = consultationFee + MEDICINE_CHARGES;

        return ResponseEntity.ok(Map.of(
                "patientName", patient.getName(),
                "doctorName", doctor.getName(),
                "consultationFee", consultationFee,
                "medicineCharges", MEDICINE_CHARGES,
                "totalAmount", total
        ));
    }
}

