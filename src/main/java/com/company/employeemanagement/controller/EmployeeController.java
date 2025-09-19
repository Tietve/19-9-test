package com.company.employeemanagement.controller;

import com.company.employeemanagement.dto.*;
import com.company.employeemanagement.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    // 1. API Tạo mới nhân viên
    @PostMapping
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto) {
        EmployeeDto result = employeeService.createEmployee(employeeDto);
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    // 2. API Cập nhật nhân viên
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(
            @PathVariable Long id,
            @RequestBody EmployeeDto employeeDto) {
        EmployeeDto result = employeeService.updateEmployee(id, employeeDto);
        return ResponseEntity.ok(result);
    }

    // 3. API Tìm kiếm nhân viên theo tên và địa chỉ
    @PostMapping("/search")
    public ResponseEntity<List<EmployeeDto>> searchEmployees(@RequestBody EmployeeSearchDto searchDto) {
        List<EmployeeDto> results = employeeService.searchEmployees(searchDto);
        return ResponseEntity.ok(results);
    }
}