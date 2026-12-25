package com.developia.hospital.repository;

import com.developia.hospital.entity.Doctor;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    List<Doctor> findByFullNameContainingIgnoreCase(String fullName);

    List<Doctor> findBySpecialty(String specialty);

    List<Doctor> findByExperienceYearsGreaterThan(Integer experienceYears);

    List<Doctor> findByDepartmentId(Long departmentId);

    @Query(value = "SELECT * FROM doctors ORDER BY experience_years DESC LIMIT 5", nativeQuery = true)
    List<Doctor> findTop5MostExperiencedDoctors();

    @Query(value = "SELECT COUNT(*) FROM doctors", nativeQuery = true)
    Long countTotalDoctors();
}
