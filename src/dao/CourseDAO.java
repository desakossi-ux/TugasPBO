/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.Course;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import config.DBConnection;

/**
 *
 * @author OSSI
 */
public class CourseDAO {
    
    private Connection connection;
    
    public CourseDAO() {
        try {
            connection = DBConnection.getConnection();
        } catch(SQLException ex) {
            Logger.getLogger(CourseDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public int create(Course course) {

        try {

            String sql = "INSERT INTO course(code, courseName, SKS) VALUES(?,?,?)";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, course.getCode());
            stmt.setString(2, course.getCourseName());
            stmt.setInt(3, course.getSKS());

            stmt.executeUpdate();

            return 1;

        } catch(SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public List<Course> getCourse(){

        List<Course> courses = new ArrayList<>();

        try {

            String sql = "SELECT * FROM course";

            PreparedStatement stmt = connection.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();


            while(rs.next()) {
                String code = rs.getString("code");
                String courseName = rs.getString("courseName");
                int SKS = rs.getInt("SKS");
                
                courses.add(new Course(
                    code,
                    courseName,
                    SKS
                ));
            }

        } catch(SQLException e) {

            e.printStackTrace();
        }
        
        return courses;
    }
    
    public int update(Course course, String code){

        try {

            String sql = "UPDATE course SET courseName=?, SKS=? WHERE code=?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, course.getCourseName());
            stmt.setInt(2, course.getSKS());
            stmt.setString(3, code);

            stmt.executeUpdate();

            return 1;

        } catch(SQLException e){

            return 0;
        }
    }
    
    public int delete(String code){
        
        try {
            
            String sql = "DELETE FROM course WHERE code=?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, code);

            stmt.executeUpdate();

            return 1;
        
        } catch(SQLException e){
            
            return 0;
        }
    }
    
    public Course getByCode(String code){
        
        try {
            
            String sql = "SELECT * FROM course WHERE code=?";

            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, code);

            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                
                return new Course(
                        rs.getString("code"),
                        rs.getString("courseName"),
                        rs.getInt("SKS")
                );

            }
        
        }catch(SQLException e){
            e.printStackTrace();
        }
        
        return null;
    }
    
    public List<Course> search(String keyword){
        
        List<Course> list = new ArrayList<>();
        
        try{
            
            String sql = "SELECT * FROM course WHERE code LIKE ? OR courseName LIKE ?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, "%" + keyword + "%");
            stmt.setString(2, "%" + keyword + "%");

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                
                Course course = new Course(
                        rs.getString("code"),
                        rs.getString("courseName"),
                        rs.getInt("SKS")
                );
                
                list.add(course);
            }
        
        }catch(SQLException e){
            e.printStackTrace();
        }
        
        return list;
    }
}

