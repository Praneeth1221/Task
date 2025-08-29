package edu.tec.controller;

import edu.tec.entity.Employee;
import edu.tec.model.EmployeeDto;
import edu.tec.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class EmployeeContoller {
@Autowired
    final EmployeeService service;

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getProfile(@PathVariable("id") Long employeeId) {
        Employee employee = service.getProfile(employeeId);
        return ResponseEntity.ok(employee);
    }


    @PutMapping("/{id}")
    public ResponseEntity<String> updateProfile(
            @PathVariable("id") Long employeeId,
            @Valid @RequestBody EmployeeDto dto) {

        service.updateProfile(employeeId, dto);
        return ResponseEntity.ok("Profile updated successfully");
    }
}

