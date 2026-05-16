package com.beyou.ems.employee_api.service;

import com.beyou.ems.employee_api.dto.EmployeeRequest;
import com.beyou.ems.employee_api.dto.EmployeeResponse;
import com.beyou.ems.employee_api.service.entity.EmployeeEntity;

import java.util.List;


public interface EmployeeService {
    public List<EmployeeEntity> findAll();
    public EmployeeEntity findById(Long id);
    public EmployeeResponse createEmployee(EmployeeRequest employeeRequest);
}
