package com.springproject.StudentApi.service;


import com.springproject.StudentApi.model.Student;
import com.springproject.StudentApi.repository.StudentRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {


    private final StudentRepo studentRepo;

    public StudentService(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }


    public Student creatStudent(Student student) {

        return studentRepo.save( student);
    }

    public List<Student> allstudents() {

        return studentRepo.findAll();
    }


    public Student getstudent(int id) {
        return studentRepo.findById(id).get();
    }

    public String removestudent(int id) {

        studentRepo.deleteById(id);
        return "the student object have been deleted successfully";
    }


    public Student updatestudent(int id, Student student) {

        Student updatestudent =   studentRepo.findById(id).get();

        updatestudent.setFirstName(student.getFirstName());
        updatestudent.setLastName(student.getLastName());
        updatestudent.setAge(student.getAge());
        updatestudent.setPhoneNumber(student.getPhoneNumber());
        updatestudent.setEmailAddress(student.getEmailAddress());
        updatestudent.setHomeTown(student.getHomeTown());
        updatestudent.setHomeCountry(student.getHomeCountry());

        return studentRepo.save(updatestudent);
    }
}
