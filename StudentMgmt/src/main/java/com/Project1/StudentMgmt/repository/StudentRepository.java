package com.Project1.StudentMgmt.repository;

import com.Project1.StudentMgmt.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {


}
