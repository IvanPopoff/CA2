package com.cct.project1.controller;

import com.cct.project1.entity.Employee;
import com.cct.project1.repository.EmployeeRepository;

import org.springframework.stereotype.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;

import jakarta.validation.Valid;

@Controller
public class EmployeeController {
  @Autowired private EmployeeRepository repo;

  @GetMapping("/")
  public String list(Model m) {
    m.addAttribute("listEmployees", repo.findAll());
    return "index";    
  }

  @GetMapping("/showNewEmployeeForm")
  public String createForm(Model m) {
    m.addAttribute("employee", new Employee());
    return "new_employee";
  }

  @PostMapping("/saveEmployee")
  public String save(@Valid @ModelAttribute Employee emp, BindingResult br) {
    if (br.hasErrors()) return emp.getEmployeeId() == null ? "new_employee" : "update_employee";
    repo.save(emp);
    return "redirect:/";
  }

  @GetMapping("/showFormForUpdate/{id}")
  public String editForm(@PathVariable Long id, Model m) {
    m.addAttribute("employee", repo.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Invalid ID:"+id)));
    return "update_employee";
  }

  @GetMapping("/deleteEmployee/{id}")
  public String delete(@PathVariable Long id) {
    repo.deleteById(id);
    return "redirect:/";
  }
}

