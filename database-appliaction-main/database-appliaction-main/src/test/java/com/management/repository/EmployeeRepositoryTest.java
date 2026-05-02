package com.management.repository;

import com.management.dto.EmployeeInfoDTO;
import com.management.entity.Company;
import com.management.entity.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private CompanyRepository companyRepository;

    private Company company;
    private Employee employee;

    @BeforeEach
    public void setup() {
        company = new Company("Test Company", "Test Location");
        companyRepository.save(company);

        employee = new Employee("Test Name", "test@example.com", 50000.0, company);
        employeeRepository.save(employee);
    }

    @Test
    public void testGetEmployeeAndCompanyInfo() {
        List<EmployeeInfoDTO> result = employeeRepository.getEmployeeAndCompanyInfo();

        assertThat(result).isNotEmpty();
        assertThat(result.get(0).getEmployeeName()).isEqualTo("Test Name");
        assertThat(result.get(0).getCompanyName()).isEqualTo("Test Company");
        assertThat(result.get(0).getSalary()).isEqualTo(50000.0);
    }

    @Test
    public void testSaveEmployee() {
        Employee e2 = new Employee("Name2", "test2@example.com", 60000.0, company);
        Employee saved = employeeRepository.save(e2);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getEmail()).isEqualTo("test2@example.com");
    }
}
