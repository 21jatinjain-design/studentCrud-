package com.crud.application.service;

import com.crud.application.entity.Student;
import com.crud.application.repo.StudentRepo;
import jakarta.persistence.Access;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
  private StudentRepo repo; //with the help of repo only we can access the variable of student class

    public Student postStudent(Student student)// getStudent or any name we want ,The first Student is the return type
    {
        return repo.save(student);
    }

    public List<Student> getAllStudents()
    {
        return repo.findAll();
    }

    public Student getStudentById(int id)
    {
        return repo.findById(id).orElse(null);
    }

    public Student updateStudentDetails(Student student)
    {
        Student updateStudent=repo.findById(student.getId()).orElse(null);
        if (updateStudent!=null)
        {
            updateStudent.setName(student.getName());
            updateStudent.setAge(student.getAge());
            repo.save(updateStudent);
            return updateStudent;
        }
return null;
    }

//    public String deleteStudent(int id)
//    {
//        repo.deleteById(id);
//        return "deleted";
//
//    }

    public String deleteStudent(int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return id +" ID Deleted";
        }
        else {
            return "id not there";
        }
    }
}
