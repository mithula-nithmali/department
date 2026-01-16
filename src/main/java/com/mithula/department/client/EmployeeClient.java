package com.mithula.department.client;

import com.mithula.department.model.Employee;


import java.util.List;


public interface EmployeeClient {
    List<Employee> findByDepartment(Long departmentId);
}
