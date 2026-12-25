package com.developia.hospital.repository;

import com.developia.hospital.entity.Department;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    @Query(value = "SELECT * FROM departments WHERE floor = :floor", nativeQuery = true)
    List<Department> findDepartmentsByFloor(@Param("floor") Integer floor);
}
