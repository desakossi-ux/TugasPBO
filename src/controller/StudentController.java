/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.List;
import model.Student;
import dao.StudentDAO;

/**
 *
 * @author OSSI
 */

public class StudentController {

    private StudentDAO studentDAO = new StudentDAO();

    public int create(Student student) {

        if (student.getNim().isEmpty()
                || student.getName().isEmpty()
                || student.getStudyProgram().isEmpty()) {
            return 0;
        }

        return studentDAO.create(student);
    }

    public List<Student> getStudent() {
        return studentDAO.getStudent();
    }

    public int update(Student student, String nim) {

        if (student.getNim().isEmpty()
                || student.getName().isEmpty()
                || student.getStudyProgram().isEmpty()) {
            return 0;
        }

        return studentDAO.update(student, nim);
    }

    public int delete(String nim) {

        if (nim.isEmpty()) {
            return 0;
        }

        return studentDAO.delete(nim);
    }

}