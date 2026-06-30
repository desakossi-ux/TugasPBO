/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author OSSI
 */
public class Course {

    private String code;
    private String courseName;
    private int sks;

    public Course() {

    }

    public Course(String code, String courseName, int sks) {
        
        this.code = code;
        this.courseName = courseName;
        this.sks = sks;
    }

    @Override
    public String toString() {
        return this.courseName;
    }
    public String getCode() {
        return code;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getSKS() {
        return sks;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setSKS(int sks) {
        this.sks = sks;
    }
}
