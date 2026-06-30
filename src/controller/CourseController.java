/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.List;
import model.Course;
import dao.CourseDAO;

/**
 *
 * @author OSSI
 */
public class CourseController {
    private CourseDAO courseDAO = new CourseDAO();

    public int create(Course course) {
        
        if(course.getCode().trim().isEmpty()
                || course.getCourseName().trim().isEmpty()){
            return 0;
        }
        
        if(course.getSKS() <= 0){
            return 0;
        }
        
        return courseDAO.create(course);
    }

    public List<Course> getCourse() {
        return courseDAO.getCourse();
    }

    public int update(Course course, String kodeMK) {
        
        if(course.getCode().trim().isEmpty()
                || course.getCourseName().trim().isEmpty()){
            return 0;
        }
        
        if(course.getSKS() <= 0){
            return 0;
        }
        
        return courseDAO.update(course, kodeMK);
    }

    public int delete(String kodeMK) {
        return courseDAO.delete(kodeMK);
    }
    
    public List<Course> search(String keyword){
        return courseDAO.search(keyword);
    }
}
