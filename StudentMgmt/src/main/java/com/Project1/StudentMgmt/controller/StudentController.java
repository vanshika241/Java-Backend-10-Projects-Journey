package com.Project1.StudentMgmt.controller;

import com.Project1.StudentMgmt.model.Student;
import com.Project1.StudentMgmt.model.StudentResponse;
import com.Project1.StudentMgmt.services.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private  final StudentService stuService;

    public  StudentController(StudentService stuService){
        this.stuService = stuService;
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student){
        return  stuService.addStudent(student);
    }

    @GetMapping
    public List<StudentResponse> getAllStudents(){
        return  stuService.getAllStudents();
    }

    @GetMapping("/{id}")
    public  StudentResponse getStudentById(@PathVariable Long id){
        return stuService.getStudentById(id);
    }

    @DeleteMapping("/{id}")
    public  String deleteStudent(@PathVariable Long id){
          stuService.deleteStudent(id);
          return "Student deleted Successfully";
    }
    @PutMapping("/{id}")
    public  Student updateStudent(@PathVariable Long id , @RequestBody Student s){
        return  stuService.updateStudent(id ,s);
    }
}
