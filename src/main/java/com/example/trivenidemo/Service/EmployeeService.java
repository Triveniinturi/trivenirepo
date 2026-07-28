package com.example.trivenidemo.Service;

import org.springframework.stereotype.Service;
import com.example.trivenidemo.Entity.Employee;
import com.example.trivenidemo.Repository.EmployeeRepository;
import com.example.trivenidemo.Service.EmployeeNotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
        private final EmployeeRepository repository;


        public EmployeeService(EmployeeRepository repository){

            this.repository=repository;

        }

        public Employee saveEmployee(Employee employee){

            return repository.save(employee);

        }

        public List<Employee> getAllEmployees(){

            return repository.findAll();

        }

        public Employee getEmployeeById(Long id){

            return repository.findById(id)
                    .orElseThrow(
                            ()->new EmployeeNotFoundException(
                                    "Employee not found with id "+id
                            ));

        }

        public Employee updateEmployee(Long id, Employee employee){


            Employee existing=getEmployeeById(id);


            existing.setName(employee.getName());

            existing.setDepartment(employee.getDepartment());

            existing.setSalary(employee.getSalary());

            existing.setEmail(employee.getEmail());


            return repository.save(existing);

        }

        public Employee patchUpdate(Long id, String name){
            Employee employee = getEmployeeById(id);
            employee.setName(name);
            Employee emp = repository.save(employee);
            return emp;
        }


        public void deleteEmployee(Long id){

            Employee employee=getEmployeeById(id);

            repository.delete(employee);

        }


    }

