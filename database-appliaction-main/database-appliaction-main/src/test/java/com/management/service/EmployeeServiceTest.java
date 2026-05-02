package com.management.service;

import com.management.entity.Company;
import com.management.entity.Employee;
import com.management.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    private Employee employee;

    @BeforeEach
    public void setup() {
        Company company = new Company("Mock Company", "Mock Location");
        employee = new Employee("Mock Name", "mock@example.com", 70000.0, company);
        employee.setId(1L);
    }

    @Test
    public void testGetAllEmployees() {
        given(employeeRepository.findAll()).willReturn(Arrays.asList(employee));

        List<Employee> result = employeeService.getAllEmployees();

        assertThat(result).isNotNull();
        assertThat(result.size()).isEqualTo(1);
    }

    @Test
    public void testGetEmployeeById_found() {
        given(employeeRepository.findById(1L)).willReturn(Optional.of(employee));

        Employee result = employeeService.getEmployeeById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
    }

    @Test
    public void testGetEmployeeById_notFound() {
        given(employeeRepository.findById(2L)).willReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            employeeService.getEmployeeById(2L);
        });
    }

    @Test
    public void testSaveEmployee() {
        given(employeeRepository.save(any(Employee.class))).willReturn(employee);

        employeeService.saveEmployee(employee);

        verify(employeeRepository).save(any(Employee.class));
    }
}
