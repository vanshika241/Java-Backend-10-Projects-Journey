package com.Project1.StudentMgmt.services;

import com.Project1.StudentMgmt.model.Student;
import com.Project1.StudentMgmt.model.StudentResponse;
import com.Project1.StudentMgmt.repository.StudentRepository;
import org.hibernate.tool.schema.spi.SchemaTruncator;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

  private  final StudentRepository strepo;

  public  StudentService(StudentRepository strepo){
      this.strepo = strepo;
  }
  public Student addStudent(Student student){
      return  strepo.save(student);
  }

  public List<StudentResponse> getAllStudents(){
      List<Student> all =   strepo.findAll();
      List<StudentResponse> res = new ArrayList<>();
      for(Student st : all){
          StudentResponse sr = new StudentResponse();
          sr.setId(String.valueOf(st.getId()));
          sr.setFirstName(st.getFirstName());
          sr.setLastName(st.getLastName());
          sr.setEmail(st.getEmail());
          sr.setCourse(st.getCourse());
          res.add(sr);
      }
      return  res;

  }

  public  StudentResponse getStudentById(Long id){
      Student st =   strepo.findById(id).orElse(null);
      StudentResponse sr = new StudentResponse();
      sr.setFirstName(st.getFirstName());
      sr.setLastName(st.getLastName());
      sr.setEmail(st.getEmail());
      sr.setCourse(st.getCourse());
      return  sr;
  }

  public  void deleteStudent(Long id){
      strepo.deleteById(id);
  }

  public  Student updateStudent(Long id , Student s){
      Student old = strepo.findById(id).orElse(null);
      if(old == null){
          throw  new RuntimeException("No student exist");
      }
      else{
          old.setFirstName(s.getFirstName());
          old.setLastName(s.getLastName());
          old.setEmail(s.getEmail());
          old.setPhone(s.getPhone());
          old.setCourse(s.getCourse());
          old.setYear(s.getYear());

          return strepo.save(old);
      }
  }



}
