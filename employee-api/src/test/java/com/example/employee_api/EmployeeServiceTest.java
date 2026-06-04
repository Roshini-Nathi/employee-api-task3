package com.example.employee_api;

import com.example.employee_api.entity.Employee;
import com.example.employee_api.repository.EmployeeRepository;
import com.example.employee_api.service.EmployeeService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService service;

    @Test
    void testGetEmployeeByIdSuccess() {

        Employee employee = new Employee();
        employee.setId(1L);

        Mockito.when(repository.findById(1L))
                .thenReturn(Optional.of(employee));

        Employee result = service.getEmployeeById(1L);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(1L, result.getId());
    }

    @Test
    void testGetEmployeeByIdNotFound() {

        Mockito.when(repository.findById(1L))
                .thenReturn(Optional.empty());

        Assertions.assertThrows(
                RuntimeException.class,
                () -> service.getEmployeeById(1L)
        );
    }
}
