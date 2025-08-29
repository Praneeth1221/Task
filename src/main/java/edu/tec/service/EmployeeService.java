package edu.tec.service;

import edu.tec.entity.Employee;
import edu.tec.model.EmployeeDto;

public interface EmployeeService {
    Employee getProfile(Long employeeId);
    void updateProfile(Long employeeId, EmployeeDto dto);
}
