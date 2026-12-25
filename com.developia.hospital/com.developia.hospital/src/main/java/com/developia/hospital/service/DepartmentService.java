package com.developia.hospital.service;

import com.developia.hospital.dto.DepartmentRequestDto;
import com.developia.hospital.dto.DepartmentResponseDto;
import com.developia.hospital.entity.Department;
import com.developia.hospital.repository.DepartmentRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public List<DepartmentResponseDto> getAllDepartments() {
        return departmentRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    public DepartmentResponseDto getDepartmentById(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Şöbə tapılmadı: " + id));
        return toResponseDto(department);
    }

    public DepartmentResponseDto createDepartment(DepartmentRequestDto requestDto) {
        Department department = new Department();
        department.setName(requestDto.getName());
        department.setFloor(requestDto.getFloor());
        department.setDescription(requestDto.getDescription());

        Department saved = departmentRepository.save(department);
        return toResponseDto(saved);
    }

    public DepartmentResponseDto updateDepartment(Long id, DepartmentRequestDto requestDto) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Şöbə tapılmadı: " + id));

        department.setName(requestDto.getName());
        department.setFloor(requestDto.getFloor());
        department.setDescription(requestDto.getDescription());

        Department updated = departmentRepository.save(department);
        return toResponseDto(updated);
    }

    public void deleteDepartment(Long id) {
        if (!departmentRepository.existsById(id)) {
            throw new RuntimeException("Şöbə tapılmadı: " + id);
        }
        departmentRepository.deleteById(id);
    }

    public List<DepartmentResponseDto> getDepartmentsByFloor(Integer floor) {
        return departmentRepository.findDepartmentsByFloor(floor)
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    private DepartmentResponseDto toResponseDto(Department department) {
        DepartmentResponseDto dto = new DepartmentResponseDto();
        dto.setId(department.getId());
        dto.setName(department.getName());
        dto.setFloor(department.getFloor());
        dto.setDescription(department.getDescription());
        return dto;
    }
}
