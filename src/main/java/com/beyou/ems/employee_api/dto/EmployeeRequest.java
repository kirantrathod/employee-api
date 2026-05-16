package com.beyou.ems.employee_api.dto;

public record EmployeeRequest(String firstName, String lastName, String email, Integer age, Double salary) {
}
