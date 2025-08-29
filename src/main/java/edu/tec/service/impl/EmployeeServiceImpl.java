package edu.tec.service.impl;

import edu.tec.entity.Employee;
import edu.tec.model.EmployeeDto;
import edu.tec.repository.EmployeeRepository;
import edu.tec.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee getProfile(Long employeeId) {
        Optional<Employee> employeeOpt = employeeRepository.findByIdNative(employeeId);
        if (employeeOpt.isEmpty()) {
            throw new RuntimeException("Employee not found with id: " + employeeId);
        }
        return employeeOpt.get();
    }

    @Override
    public void updateProfile(Long employeeId, EmployeeDto dto) {
        Optional<Employee> employeeOpt = employeeRepository.findByIdNative(employeeId);
        if (employeeOpt.isEmpty()) {
            throw new RuntimeException("Employee not found with id: " + employeeId);
        }

        employeeRepository.updateEmployeeProfile(
                employeeId,
                dto.getPersonalPhone(),
                dto.getPersonalEmail(),
                dto.getPermanentAddress(),
                dto.getCurrentAddress(),
                dto.getEmergencyContactName(),
                dto.getEmergencyContactNumber(),
                dto.getProfilePicture()
        );
    }

}
