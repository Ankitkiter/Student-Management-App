package com.example.student_management_app;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



import java.util.HashMap;
import java.util.Map;
@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
     StudentService studentService;
    // API Endpoint
    @GetMapping("/get-student") // https://student-app.com/get-student?id=5000
    public ResponseEntity<Student> getStudent(@RequestParam("id") int admNo){
        Student student = studentService.getStudent(admNo);
        return new ResponseEntity<>(student, HttpStatus.OK);
    }

    @GetMapping("/get-student-by-path/{id}") // https://student-app.com/get-student-by-path/2000
    public ResponseEntity getStudentByPathVariable(@PathVariable("id") int admNo){
        Student student = studentService.getStudentByPathVariable(admNo);
        return new ResponseEntity(student,HttpStatus.OK);
    }

    @PostMapping("/add")   // https://student-app.com/add
    public ResponseEntity addStudent(@RequestBody Student student){
        String message = studentService.addStudent(student);
        return new ResponseEntity(message,HttpStatus.CREATED);
    }

    @PostMapping("/add-teacher")
    public ResponseEntity<String> addTeacher(@RequestBody Teacher teacher){
         String message = studentService.addTeacher(teacher);
        return new ResponseEntity<>(message,HttpStatus.CREATED);
    }

    // get to find a teacher by name

    @GetMapping("/get-teacher-by-name/{name}")
    public ResponseEntity<Teacher> getTeacherByName(@PathVariable("name")String name){
        Teacher teacher = studentService.getTeacherByName(name);
        return new ResponseEntity<>(teacher,HttpStatus.FOUND);
    }

    @GetMapping("/get-all-students")
    public ResponseEntity<List<String>>getAllStudents(){
        List<String> students = studentService.getAllStudents();
        return new ResponseEntity<>(students,HttpStatus.FOUND);
    }

    @DeleteMapping("/delete-teacher-by-name")
    public ResponseEntity<String> deleteTeacherByName(@RequestParam("name")String teacherName){
        studentService.deleteTeacherByName(teacherName);
        return new ResponseEntity<>("Teacher deleted successfully",HttpStatus.ACCEPTED);
    }

    @PutMapping("/add-student-teacher-pair")
    public ResponseEntity<String> addStudentTeacherPair(@RequestParam Integer studentid,
                                                        @RequestParam Integer teacherid){
        studentService.addStudentTeacherPair(studentid,teacherid);
        return new ResponseEntity<>("Student Teacher Pair added!!",HttpStatus.ACCEPTED);
    }

    @GetMapping ("/get-students-by-teacher-id/{teacherId}")
    public ResponseEntity<List<String>> getStudentsByTeacherId(@PathVariable Integer teacherId){
        List<String> students = studentService.getStudentsByTeacherById(teacherId);
        return new ResponseEntity<>(students,HttpStatus.OK);
    }
}
