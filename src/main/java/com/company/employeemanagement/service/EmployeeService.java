package com.company.employeemanagement.service;

import com.company.employeemanagement.dto.*;
import java.util.List;

public interface EmployeeService {

    // 1. Tạo mới nhân viên
    EmployeeDto createEmployee(EmployeeDto employeeDto);

    // 2. Cập nhật nhân viên
    EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto);

    // 3. Tìm kiếm nhân viên
    List<EmployeeDto> searchEmployees(EmployeeSearchDto searchDto);
}