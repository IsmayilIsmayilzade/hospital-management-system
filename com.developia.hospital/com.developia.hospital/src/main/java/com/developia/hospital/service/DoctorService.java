package com.developia.hospital.service;

import com.developia.hospital.dto.DoctorRequestDto;
import com.developia.hospital.dto.DoctorResponseDto;
import com.developia.hospital.entity.Department;
import com.developia.hospital.entity.Doctor;
import com.developia.hospital.repository.DepartmentRepository;
import com.developia.hospital.repository.DoctorRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;

    public DoctorService(DoctorRepository doctorRepository, DepartmentRepository departmentRepository) {
        this.doctorRepository = doctorRepository;
        this.departmentRepository = departmentRepository;
    }

    public List<DoctorResponseDto> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    public DoctorResponseDto getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Həkim tapılmadı: " + id));
        return toResponseDto(doctor);
    }

    public DoctorResponseDto createDoctor(DoctorRequestDto requestDto) {
        Department department = departmentRepository.findById(requestDto.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Şöbə tapılmadı: " + requestDto.getDepartmentId()));

        Doctor doctor = new Doctor();
        doctor.setFullName(requestDto.getFullName());
        doctor.setSpecialty(requestDto.getSpecialty());
        doctor.setEmail(requestDto.getEmail());
        doctor.setExperienceYears(requestDto.getExperienceYears());
        doctor.setDepartment(department);

        Doctor saved = doctorRepository.save(doctor);
        return toResponseDto(saved);
    }

    public DoctorResponseDto updateDoctor(Long id, DoctorRequestDto requestDto) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Həkim tapılmadı: " + id));

        Department department = departmentRepository.findById(requestDto.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Şöbə tapılmadı: " + requestDto.getDepartmentId()));

        doctor.setFullName(requestDto.getFullName());
        doctor.setSpecialty(requestDto.getSpecialty());
        doctor.setEmail(requestDto.getEmail());
        doctor.setExperienceYears(requestDto.getExperienceYears());
        doctor.setDepartment(department);

        Doctor updated = doctorRepository.save(doctor);
        return toResponseDto(updated);
    }

    public void deleteDoctor(Long id) {
        if (!doctorRepository.existsById(id)) {
            throw new RuntimeException("Həkim tapılmadı: " + id);
        }
        doctorRepository.deleteById(id);
    }

    public List<DoctorResponseDto> searchDoctorsByName(String fullName) {
        return doctorRepository.findByFullNameContainingIgnoreCase(fullName)
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    public List<DoctorResponseDto> getDoctorsBySpecialty(String specialty) {
        return doctorRepository.findBySpecialty(specialty)
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    public List<DoctorResponseDto> getDoctorsWithExperienceGreaterThan(Integer experienceYears) {
        return doctorRepository.findByExperienceYearsGreaterThan(experienceYears)
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    public List<DoctorResponseDto> getDoctorsByDepartmentId(Long departmentId) {
        if (!departmentRepository.existsById(departmentId)) {
            throw new RuntimeException("Şöbə tapılmadı: " + departmentId);
        }
        return doctorRepository.findByDepartmentId(departmentId)
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    public List<DoctorResponseDto> getTop5MostExperiencedDoctors() {
        return doctorRepository.findTop5MostExperiencedDoctors()
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    public Long getTotalDoctorsCount() {
        return doctorRepository.countTotalDoctors();
    }

    private DoctorResponseDto toResponseDto(Doctor doctor) {
        DoctorResponseDto dto = new DoctorResponseDto();
        dto.setId(doctor.getId());
        dto.setFullName(doctor.getFullName());
        dto.setSpecialty(doctor.getSpecialty());
        dto.setEmail(doctor.getEmail());
        dto.setExperienceYears(doctor.getExperienceYears());
        if (doctor.getDepartment() != null) {
            dto.setDepartmentId(doctor.getDepartment().getId());
            dto.setDepartmentName(doctor.getDepartment().getName());
        }
        return dto;
    }
}
