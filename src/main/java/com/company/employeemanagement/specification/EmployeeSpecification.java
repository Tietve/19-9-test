package com.company.employeemanagement.specification;

import com.company.employeemanagement.dto.EmployeeSearchDto; // Viết hoa E
import com.company.employeemanagement.entity.Employee;
import jakarta.persistence.criteria.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class EmployeeSpecification {

    public static Specification<Employee> filter(EmployeeSearchDto criteria) { // Viết hoa E
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (StringUtils.isNotEmpty(criteria.getName())) {
                predicates.add(cb.like(cb.upper(root.get("name")),
                        "%" + criteria.getName().toUpperCase().trim() + "%"));
            }

            if (StringUtils.isNotEmpty(criteria.getAddress())) {
                predicates.add(cb.like(cb.upper(root.get("address")),
                        "%" + criteria.getAddress().toUpperCase().trim() + "%"));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}