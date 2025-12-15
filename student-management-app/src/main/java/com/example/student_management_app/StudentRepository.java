package com.example.student_management_app;
import java.util.List;


import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@Repository
public class StudentRepository {

    Map<Integer,Student> studentDb = new HashMap<>();
    Map<Integer,Teacher> teachersDb = new HashMap<>();

    Map<Integer, List<Integer>> teacherStudentsDb = new HashMap<>();

    public Student getStudent(int admNo){
        return studentDb.get(admNo);
    }

    public Student getStudentByPathVariable(int admNo) {
        return studentDb.get(admNo);
    }

    public void addStudent(Student student) {
        studentDb.put(student.getAdmNo(),student);
    }

    public void addTeacher(Teacher teacher) {
        teachersDb.put(teacher.getId(),teacher);
    }

    public Teacher getTeacherByName(String name) {

        for(Integer teacherId: teachersDb.keySet()){
            if(teachersDb.get(teacherId).getName().equals(name)){
                return teachersDb.get(teacherId);
            }
        }
        return null;
    }

    public List<String> getAllStudents() {
        List<String>students = new ArrayList<>();
        for(Integer id: studentDb.keySet()){
            students.add(studentDb.get(id).getName());
        }
        return students;
    }

    public void deleteTeacherByName(String teacherName) {

        int teacherId = -1;
        for(Integer id: teachersDb.keySet()){
            if(teachersDb.get(id).getName().equals(teacherName)){
                teacherId = id;
                break;
            }
        }

        if(teacherId!=-1){
            teachersDb.remove(teacherId);
        }
    }

    public void addStudentTeacherPair(Integer studentid, Integer teacherid) {
        if(studentDb.containsKey(studentid) && teachersDb.containsKey(teacherid)){
            if(!teacherStudentsDb.containsKey(teacherid)){
                teacherStudentsDb.put(teacherid,new ArrayList<>());
            }
            teacherStudentsDb.get(teacherid).add(studentid);
        }
    }

    public List<String> getStudentsByTeacherById(Integer teacherId) {
        List<Integer> studentIds = teacherStudentsDb.get(teacherId);
        List<String> students = new ArrayList<>();
        if(studentIds!=null){
            for (int studentId: studentIds) {
                students.add(studentDb.get(studentId).getName());
            }
    }
        return students;
    }
}
