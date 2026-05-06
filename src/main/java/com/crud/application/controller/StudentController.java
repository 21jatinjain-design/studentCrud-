package com.crud.application.controller;

import com.crud.application.entity.Student;
import com.crud.application.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@RequestMapping("/student")
public class StudentController {

    @Autowired
   private StudentService studentService;

    @PostMapping("/studentEntry")
    public Student saveStudent(@RequestBody Student student)
    {
        return studentService.postStudent(student);
    }

    @GetMapping("/getStudent")
    public List<Student> getDetails()
    {
        return studentService.getAllStudents();
    }

    @GetMapping("/getStudentById/{id}")
    public Student fetchDetail(@PathVariable int id )
    {
        return studentService.getStudentById(id);
    }

    @PutMapping("/updateStudent")
    public Student updateStudentDetail(@RequestBody Student student)
    {
        return studentService.updateStudentDetails(student);
    }

    @DeleteMapping("/deleteStudent/{id}")
    public String deleteAccount(@PathVariable int id)
    {
        return studentService.deleteStudent(id);
    }
}
