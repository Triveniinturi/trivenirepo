package com.example.trivenidemo.Controller;

import com.example.trivenidemo.Entity.Employee;
import com.example.trivenidemo.Service.EmployeeService;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/employees")
public class EmployeeController {
        private final EmployeeService service;

        public EmployeeController(EmployeeService service){

            this.service=service;

        }
        //CREATE

        @PostMapping
        public Employee createEmployee(
                @RequestBody Employee employee){

            return service.saveEmployee(employee);

        }



        //READ ALL

        @GetMapping
        public List<Employee> getAllEmployees(){

            return service.getAllEmployees();

        }




        //READ BY ID

        @GetMapping("/{id}")
        public Employee getEmployee(
                @PathVariable Long id){

            return service.getEmployeeById(id);

        }




        //UPDATE

        @PutMapping("/{id}")
        public Employee updateEmployee(
                @PathVariable Long id,
                @RequestBody Employee employee){


            return service.updateEmployee(id,employee);

        }

        //Patch update
        @PatchMapping("/{id}/{name}")
            public Employee patchUpdate(@PathVariable Long id, @PathVariable String name){
                return service.patchUpdate(id,name);
            }




        //DELETE

        @DeleteMapping("/{id}")
        public String deleteEmployee(
                @PathVariable Long id){


            service.deleteEmployee(id);

            return "Employee deleted successfully";

        }



}
