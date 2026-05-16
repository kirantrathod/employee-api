package com.beyou.ems.employee_api.service.impl;

import com.beyou.ems.employee_api.dto.EmployeeRequest;
import com.beyou.ems.employee_api.dto.EmployeeResponse;
import com.beyou.ems.employee_api.repository.EmployeeRepository;
import com.beyou.ems.employee_api.service.EmployeeService;
import com.beyou.ems.employee_api.service.entity.EmployeeEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<EmployeeEntity> findAll() {
        return employeeRepository.findAll();
    }

    @Override
    public EmployeeEntity findById(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }


    @Override
    public EmployeeResponse createEmployee(EmployeeRequest employeeRequest) {
        EmployeeResponse employeeResponse = null;
        EmployeeEntity employeeEntity = new EmployeeEntity();
        employeeEntity.setFirstName(employeeRequest.firstName());
        employeeEntity.setLastName(employeeRequest.lastName());
        employeeEntity.setEmail(employeeRequest.email());
        employeeEntity.setSalary(employeeRequest.salary());
        Optional<EmployeeEntity> employeeEntity1 = Optional.of(employeeRepository.save(employeeEntity));
        employeeResponse = new EmployeeResponse(employeeEntity1.get().getId());

        return employeeResponse;
    }
}
