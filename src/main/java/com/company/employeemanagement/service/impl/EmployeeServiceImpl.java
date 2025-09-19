package com.company.employeemanagement.service.impl;

import com.company.employeemanagement.dto.*;
import com.company.employeemanagement.entity.Employee;
import com.company.employeemanagement.mapper.EmployeeMapper;
import com.company.employeemanagement.repository.EmployeeRepository;
import com.company.employeemanagement.service.EmployeeService;
import com.company.employeemanagement.specification.EmployeeSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    @Transactional
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        Employee employee = employeeMapper.dtoToEntity(employeeDto);
        Employee savedEmployee = employeeRepository.save(employee);
        return employeeMapper.entityToDto(savedEmployee);
    }

    @Override
    @Transactional
    public EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy nhân viên với ID: " + id));

        // Cập nhật thông tin
        employee.setName(employeeDto.getName());
        employee.setDateOfBirth(employeeDto.getDateOfBirth());
        employee.setAddress(employeeDto.getAddress());
        employee.setDepartment(employeeDto.getDepartment());
        employee.setJoinDate(employeeDto.getJoinDate());

        Employee updatedEmployee = employeeRepository.save(employee);
        return employeeMapper.entityToDto(updatedEmployee);
    }

    @Override
    public List<EmployeeDto> searchEmployees(EmployeeSearchDto searchDto) {
        List<Employee> employees = employeeRepository.findAll(
                EmployeeSpecification.filter(searchDto)
        );

        return employees.stream()
                .map(employeeMapper::entityToDto)
                .collect(Collectors.toList());
    }
}