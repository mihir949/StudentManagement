package com.example.studentmanagement.service;

import com.example.studentmanagement.dao.StudentDAO;
import com.example.studentmanagement.exception.StudentNotFoundException;
import com.example.studentmanagement.model.Student;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class StudentService {

    private final StudentDAO studentDAO;

    public StudentService(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    public Student addStudent(Student student) throws SQLException {
        studentDAO.addStudent(student);
        return student;
    }

    public List<Student> getAllStudents() throws SQLException {
        return studentDAO.getAllStudents();
    }

    public Student getStudentById(int id) throws SQLException {
        Student student = studentDAO.getStudentById(id);
        if (student == null) {
            throw new StudentNotFoundException("Student not found with id: " + id);
        }
        return student;
    }

    public Student updateStudent(int id, Student updatedStudent) throws SQLException {
        Student existingStudent = studentDAO.getStudentById(id);
        if (existingStudent == null) {
            throw new StudentNotFoundException("Student not found with id: " + id);
        }

        existingStudent.setName(updatedStudent.getName());
        existingStudent.setEmail(updatedStudent.getEmail());
        existingStudent.setAge(updatedStudent.getAge());
        existingStudent.setCourse(updatedStudent.getCourse());

        boolean updated = studentDAO.updateStudent(id, existingStudent);
        if (!updated) {
            throw new StudentNotFoundException("Student not found with id: " + id);
        }

        return existingStudent;
    }

    public void deleteStudent(int id) throws SQLException {
        boolean deleted = studentDAO.deleteStudent(id);
        if (!deleted) {
            throw new StudentNotFoundException("Student not found with id: " + id);
        }
    }
}

