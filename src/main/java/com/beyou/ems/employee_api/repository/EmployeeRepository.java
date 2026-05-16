package com.beyou.ems.employee_api.repository;

import com.beyou.ems.employee_api.service.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {
}
