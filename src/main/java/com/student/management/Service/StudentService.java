package com.student.management.Service;

import com.student.management.Entity.StudentEntity;
import org.springframework.stereotype.Service;

import com.student.management.Repository.StudentRepo;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//import static StudentService.studentRepo;


@Service
public class StudentService {
    public static StudentRepo studentRepo;
    public StudentService(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    //add or post student
    public static StudentEntity saveStudent(StudentEntity studentEntity){
        return studentRepo.save(studentEntity);
    }
//get all students
    public List<StudentEntity> getAllStudents(){
        List<StudentEntity> StudentRepo = new ArrayList<>();
        StudentRepo.add(new StudentEntity());
        return studentRepo.findAll();
    }
//update by id
  public StudentEntity updateStudent (Integer id,StudentEntity studentDetails){
        return studentRepo.findById(id).map(studentEntity ->{
            studentEntity.setName(studentDetails.getName());
            studentEntity.setPercentage(studentDetails.getPercentage());
            studentEntity.setDepartment(studentDetails.getDepartment());
            return  studentRepo.save(studentEntity);
        }).orElseThrow(()-> new RuntimeException("Student not found by id" + id));
        }


    //get by id

    public StudentEntity getStudentid(Integer id){
        Optional<StudentEntity> studentEntity= StudentService.studentRepo.findById(id);
        if (studentEntity.isEmpty()) {
            throw new RuntimeException("Student not found by entered id: " + id);
        }
        return studentEntity.get();

    }
//delete by id
    public  void deletebyid (Integer id){
        if(!StudentService.studentRepo.existsById(id)){
            throw new RuntimeException("Student id is not found:"+id);
        }
        StudentService.studentRepo.deleteById(id);
    }
}
