package com.student.management.Controller;

import com.student.management.Entity.StudentEntity;
import com.student.management.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PageController {

    @Autowired
    private StudentRepo studentRepo;

    // Show Add Form
    @GetMapping("/ui/form")
    public String showForm(Model model) {
        model.addAttribute("student", new StudentEntity());
        return "student_form";
    }

    // Save (ADD + UPDATE)
    @PostMapping("/ui/save")
    public String saveStudent(@ModelAttribute StudentEntity student) {
        System.out.println("SAVE WORKING: " + student.getName());
        studentRepo.save(student);
        return "redirect:/";
    }

    // List Students
    @GetMapping("/")
    public String listStudents(Model model) {
        model.addAttribute("students", studentRepo.findAll());
        return "studentmanagement";
    }

    // Edit (reuse same form)
    @GetMapping("/ui/edit/{id}")
    public String editStudent(@PathVariable Integer id, Model model) {
        StudentEntity student = studentRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Id: " + id));

        model.addAttribute("student", student);
        return "student_form";
    }

    // Delete
    @GetMapping("/ui/delete/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        studentRepo.deleteById(id);
        return "redirect:/";
    }
}