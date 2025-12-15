package com.example.student_management_app;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Service

public class StudentService {

    @Autowired
    StudentRepository studentRepository ;

    public Student getStudent(int admNo) {
        return studentRepository.getStudent(admNo);
    }

    public Student getStudentByPathVariable(int admNo) {
        return studentRepository.getStudentByPathVariable(admNo);
    }

    public String addStudent(Student student) {
        studentRepository.addStudent(student);
        return "Student added successfully!";
    }

    public String addTeacher(Teacher teacher) {
        studentRepository.addTeacher(teacher);
        return "Teacher added successfully";
    }

    public Teacher getTeacherByName(String name) {
        return studentRepository.getTeacherByName(name);
    }

    public List<String> getAllStudents() {
        return studentRepository.getAllStudents();
    }

    public void deleteTeacherByName(String teacherName) {
        studentRepository.deleteTeacherByName(teacherName);
    }

    public void addStudentTeacherPair(Integer studentid, Integer teacherid) {
        studentRepository.addStudentTeacherPair(studentid,teacherid);
    }

    public List<String> getStudentsByTeacherById(Integer teacherId) {
        return studentRepository.getStudentsByTeacherById(teacherId);
    }
}
