package com.student.management.Controller;


import com.student.management.Entity.StudentEntity;
import com.student.management.Service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Post student
    @PostMapping("/add")
    public StudentEntity createstudent(@RequestBody StudentEntity studentEntity) {
        return StudentService.saveStudent(studentEntity);
    }
//get all students list
    @GetMapping("/getall")
    public List<StudentEntity>getAllStudents(){
        return  studentService.getAllStudents();
    }
//update student
   @PutMapping("/update/{id}")
    public StudentEntity updateStudent(@PathVariable Integer id,@RequestBody StudentEntity studentEntity){
        return studentService.updateStudent(id,studentEntity);
   }
   //get student by id
   @GetMapping("/student/{id}")
   public StudentEntity getsudentid(@PathVariable Integer id){
 return  studentService.getStudentid(id);
   }
   //delete student by id
   @DeleteMapping("/delete/{id}")
    public String  deletestudent(@PathVariable Integer id){
        studentService.deletebyid(id);
        return "Student id"  + id + "was deleted successfully.";
   }

}
