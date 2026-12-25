package com.developia.hospital.controller;

import com.developia.hospital.dto.DoctorRequestDto;
import com.developia.hospital.dto.DoctorResponseDto;
import com.developia.hospital.service.DoctorService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping
    public ResponseEntity<List<DoctorResponseDto>> getAllDoctors() {
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorResponseDto> getDoctorById(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }

    @PostMapping
    public ResponseEntity<DoctorResponseDto> createDoctor(@Valid @RequestBody DoctorRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.createDoctor(requestDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DoctorResponseDto> updateDoctor(@PathVariable Long id,
                                                        @Valid @RequestBody DoctorRequestDto requestDto) {
        return ResponseEntity.ok(doctorService.updateDoctor(id, requestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<DoctorResponseDto>> searchDoctorsByName(@RequestParam String name) {
        return ResponseEntity.ok(doctorService.searchDoctorsByName(name));
    }

    @GetMapping("/specialty")
    public ResponseEntity<List<DoctorResponseDto>> getDoctorsBySpecialty(@RequestParam String specialty) {
        return ResponseEntity.ok(doctorService.getDoctorsBySpecialty(specialty));
    }

    @GetMapping("/experience")
    public ResponseEntity<List<DoctorResponseDto>> getDoctorsWithExperienceGreaterThan(@RequestParam Integer years) {
        return ResponseEntity.ok(doctorService.getDoctorsWithExperienceGreaterThan(years));
    }

    @GetMapping("/top5")
    public ResponseEntity<List<DoctorResponseDto>> getTop5MostExperiencedDoctors() {
        return ResponseEntity.ok(doctorService.getTop5MostExperiencedDoctors());
    }

    @GetMapping("/count")
    public ResponseEntity<Long> getTotalDoctorsCount() {
        return ResponseEntity.ok(doctorService.getTotalDoctorsCount());
    }
}
