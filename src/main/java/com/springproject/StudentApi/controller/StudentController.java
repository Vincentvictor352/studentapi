package com.springproject.StudentApi.controller;

import com.springproject.StudentApi.model.Student;
import com.springproject.StudentApi.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }


    @PostMapping("newstudent")
    public Student createStudent(@RequestBody Student student){

        return studentService.creatStudent( student);
    }

    @GetMapping("allstudents")
    public List<Student> allstudents(){

        return studentService.allstudents();
    }

    @GetMapping("student/{id}")
    public Student getstudent(@PathVariable int id){

        return studentService.getstudent(id);

}

    @DeleteMapping("remove/{id}")
    public String removestudent(@PathVariable int id){

        return studentService.removestudent(id);

    }


    @GetMapping("update/{id}")
    public Student updatestudent(@PathVariable int id, @RequestBody Student student){

        return studentService.updatestudent(id,student);

    }




}
