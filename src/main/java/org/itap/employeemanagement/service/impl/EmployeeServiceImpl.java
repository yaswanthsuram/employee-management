package org.itap.employeemanagement.service.impl;

import org.itap.employeemanagement.entity.Employee;
import org.itap.employeemanagement.kafka.event.EmployeeEvent;
import org.itap.employeemanagement.kafka.producer.EmployeeEventProducer;
import org.itap.employeemanagement.repository.EmployeeRepository;
import org.itap.employeemanagement.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeEventProducer employeeEventProducer;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository,
                               EmployeeEventProducer employeeEventProducer) {
        this.employeeRepository = employeeRepository;
        this.employeeEventProducer = employeeEventProducer;
    }

    @Override
    public Employee createEmployee(Employee employee) {
        Employee savedEmployee = employeeRepository.save(employee);

        EmployeeEvent employeeEvent = new EmployeeEvent(
                "EMPLOYEE_CREATED",
                savedEmployee.getId(),
                savedEmployee.getFirstName(),
                savedEmployee.getLastName(),
                savedEmployee.getEmail()
        );

        employeeEventProducer.sendEmployeeEvent(employeeEvent);

        return savedEmployee;
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new org.itap.employeemanagement.exception.ResourceNotFoundException(
                        "Employee not found with id: " + id
                ));
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {
        Employee existing = getEmployeeById(id);

        existing.setFirstName(employee.getFirstName());
        existing.setLastName(employee.getLastName());
        existing.setEmail(employee.getEmail());

        Employee updatedEmployee = employeeRepository.save(existing);

        EmployeeEvent employeeEvent = new EmployeeEvent(
                "EMPLOYEE_UPDATED",
                updatedEmployee.getId(),
                updatedEmployee.getFirstName(),
                updatedEmployee.getLastName(),
                updatedEmployee.getEmail()
        );

        employeeEventProducer.sendEmployeeEvent(employeeEvent);

        return updatedEmployee;
    }

    @Override
    public void deleteEmployee(Long id) {
        Employee existing = getEmployeeById(id);

        employeeRepository.delete(existing);

        EmployeeEvent employeeEvent = new EmployeeEvent(
                "EMPLOYEE_DELETED",
                existing.getId(),
                existing.getFirstName(),
                existing.getLastName(),
                existing.getEmail()
        );

        employeeEventProducer.sendEmployeeEvent(employeeEvent);
    }
}