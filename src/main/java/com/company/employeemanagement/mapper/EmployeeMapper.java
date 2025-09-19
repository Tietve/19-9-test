package com.company.employeemanagement.mapper;

import com.company.employeemanagement.dto.EmployeeDto;
import com.company.employeemanagement.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public Employee dtoToEntity(EmployeeDto dto) {
        return Employee.builder()
                .id(dto.getId())
                .name(dto.getName())
                .dateOfBirth(dto.getDateOfBirth())
                .address(dto.getAddress())
                .department(dto.getDepartment())
                .joinDate(dto.getJoinDate())
                .build();
    }

    public EmployeeDto entityToDto(Employee entity) {
        return EmployeeDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .dateOfBirth(entity.getDateOfBirth())
                .address(entity.getAddress())
                .department(entity.getDepartment())
                .joinDate(entity.getJoinDate())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}