package com.beyou.ems.employee_api.controller;

import com.beyou.ems.employee_api.dto.EmployeeRequest;
import com.beyou.ems.employee_api.dto.EmployeeResponse;
import com.beyou.ems.employee_api.service.EmployeeService;
import com.beyou.ems.employee_api.service.entity.EmployeeEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    private final EmployeeService employeeService;

    EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public ResponseEntity<EmployeeResponse> createUser(@RequestBody EmployeeRequest employeeRequest){
        EmployeeResponse response = employeeService.createEmployee(employeeRequest);
        if(response != null){
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.internalServerError().build();
    }

    @GetMapping
    public ResponseEntity<List<EmployeeEntity>> getAllEmployees(){
        if(employeeService.findAll().isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok().body(employeeService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeEntity> getEmployeeById(@PathVariable Long id){
        EmployeeEntity entity = employeeService.findById(id);
        if(entity != null){
            return ResponseEntity.ok().body(employeeService.findById(id));
        }
        return ResponseEntity.notFound().build();
    }

}
