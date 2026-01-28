package com.codingshuttle.learningpringBootApp.Controller;

import com.codingshuttle.learningpringBootApp.DTO.EmployeeDTO;
import com.codingshuttle.learningpringBootApp.EmployeeRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/employees")
public class EmployeesController {

//    @GetMapping(path = "/getScrectMessage")
//    public String MySecretMessage() {
//        return "Top Screct code: eywdbfri";
//    }



    @GetMapping(path = "/{employeeId}")
    public EmployeeDTO getAllEnployeeById(@PathVariable Long employeeId){
        return new EmployeeDTO(employeeId, "Harshit" , "harshit@gmail.com" , 19);
    }

    @GetMapping
    public String getAllEmployeesByAge(@RequestParam Integer age){
        return "Hi age : " + age;
    }

//    @PostMapping
//    public String createNewEmployee(){
//        return "Hello POST Mapping";
//    }
}
