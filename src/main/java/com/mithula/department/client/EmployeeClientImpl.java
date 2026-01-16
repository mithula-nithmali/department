package com.mithula.department.client;

import com.mithula.department.model.Employee;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Component
public class EmployeeClientImpl implements  EmployeeClient{

    private final RestTemplate restTemplate;

    public EmployeeClientImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public List<Employee> findByDepartment(Long departmentId) {
        // "EMPLOYEE" here is the Eureka service name if using @LoadBalanced
        String url = "http://employee/employee/department/{departmentId}";

        ResponseEntity<Employee[]> response = restTemplate.getForEntity(
                url,
                Employee[].class,
                departmentId
        );

        return Arrays.asList(response.getBody());
    }
}
