package com.StudentManagementSystem.SMS.repository;

import com.StudentManagementSystem.SMS.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer> {
}
