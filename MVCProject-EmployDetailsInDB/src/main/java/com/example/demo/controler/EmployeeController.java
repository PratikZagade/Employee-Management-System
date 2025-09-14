package com.example.demo.controler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Entity.Employee;
import com.example.demo.service.EmployeeService;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @GetMapping("emp")
    public String showForm() {
        return "emp";
    }

    @PostMapping("/addEmployee")
    public String addEmployee(@ModelAttribute Employee employee, Model model) {
        service.addEmployee(employee);
        model.addAttribute("msg", "Employee added successfully!");
        return "result";
    }

    @GetMapping("/getEmployee")
    public String getEmployee(@RequestParam int id, Model model) {
        Employee emp = service.getEmployee(id);
        model.addAttribute("emp", emp);
        return "result";
    }

    @GetMapping("/deleteEmployee")
    public String deleteEmployee(@RequestParam int id, Model model) {
        service.deleteEmployee(id);
        model.addAttribute("msg", "Employee deleted successfully!");
        return "result";
    }
}
