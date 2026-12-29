
package hospital.controller;

import hospital.Appointment;
import hospital.Patient;
import hospital.Doctor;
import hospital.repository.AppointmentRepository;
import hospital.repository.PatientRepository;
import hospital.repository.DoctorRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public AppointmentController(
            AppointmentRepository appointmentRepository,
            PatientRepository patientRepository,
            DoctorRepository doctorRepository) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
    }

    @PostMapping
    public ResponseEntity<?> addAppointment(@RequestBody Appointment appointment) {

        Patient patient = patientRepository.findById(
                appointment.getPatient().getId()).orElse(null);

        Doctor doctor = doctorRepository.findById(
                appointment.getDoctor().getId()).orElse(null);

        if (patient == null || doctor == null) {
            return ResponseEntity.badRequest()
                    .body("Invalid patient ID or doctor ID");
        }

        appointment.setAppointmentId(0);
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        return ResponseEntity.ok(appointmentRepository.save(appointment));
    }

    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointmentById(
            @PathVariable int id) {
        return appointmentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAppointment(
            @PathVariable int id,
            @RequestBody Appointment updatedAppointment) {

        return appointmentRepository.findById(id)
                .map(appointment -> {

                    Patient patient = patientRepository.findById(
                            updatedAppointment.getPatient().getId()).orElse(null);

                    Doctor doctor = doctorRepository.findById(
                            updatedAppointment.getDoctor().getId()).orElse(null);

                    if (patient == null || doctor == null) {
                        return ResponseEntity.badRequest()
                                .body("Invalid patient ID or doctor ID");
                    }

                    appointment.setPatient(patient);
                    appointment.setDoctor(doctor);
                    appointment.setAppointmentDate(
                            updatedAppointment.getAppointmentDate());

                    return ResponseEntity.ok(appointmentRepository.save(appointment));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable int id) {

        if (!appointmentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        appointmentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
