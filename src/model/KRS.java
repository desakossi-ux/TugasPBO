/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import model.Lecturer;
import model.Course;

/**
 *
 * @author OSSI
 */
public class KRS {

    private int idKRS;
    private Student student;
    private Course course;
    private Lecturer lecturer;
    private double score;
    private String grade;
    private int semester;

    // Constructor untuk data baru
    public KRS(Student student, Course course, Lecturer lecturer, double score) {
        this.student = student;
        this.course = course;
        this.lecturer = lecturer;
        this.score = score;
        this.grade = setGrade();
    }

    // Constructor untuk data dari database
    public KRS(int idKRS, Student student, Course course, Lecturer lecturer, double score) {
        this.idKRS = idKRS;
        this.student = student;
        this.course = course;
        this.lecturer = lecturer;
        this.score = score;
        this.grade = setGrade();
    }
    public int getIdKRS() {
        return idKRS;
    }

    public void setIdKRS(int idKRS) {
        this.idKRS = idKRS;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Lecturer getLecturer() {
        return lecturer;
    }

    public void setLecturer(Lecturer lecturer) {
        this.lecturer = lecturer;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
        this.grade = setGrade();
    }

    public String getGrade() {
        return grade;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    private String setGrade() {

        if (score >= 85)
            return "A";
        else if (score >= 75)
            return "B";
        else if (score >= 60)
            return "C";
        else
            return "D";
    }
}
