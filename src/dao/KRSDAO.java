/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.KRS;
import model.Student;
import model.Course;
import model.Lecturer;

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
public class KRSDAO {
    private Connection connection;


    public KRSDAO(){

        try {

            connection = DBConnection.getConnection();

        } catch(SQLException ex) {

            Logger.getLogger(KRSDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public int create(KRS krs){

        try {

            String sql = "INSERT INTO krs(NIM,kodeMK,nidn,nilai) VALUES(?,?,?,?)";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, krs.getStudent().getNim());
            stmt.setString(2, krs.getCourse().getCode());
            stmt.setString(3, krs.getLecturer().getNidn());
            stmt.setDouble(4, krs.getScore());

            stmt.executeUpdate();

            return 1;

        } catch(SQLException e){
            e.printStackTrace();
            return 0;
        }
    }
    
    public List<KRS> getKRS() {
        
        List<KRS> dataKRS = new ArrayList<>();
        
        try {
            
            String sql =
                "SELECT k.idKRS, s.nim, s.name, " +
                "c.code, c.courseName, c.SKS, " +
                "l.nidn, l.name AS lecturerName, l.expertise, " +
                "k.nilai " +
                "FROM krs k " +
                "JOIN students s ON k.NIM = s.nim " +
                "JOIN course c ON k.kodeMK = c.code " +
                "JOIN lecturer l ON k.nidn = l.nidn";

            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                
                Student student = new Student(
                        "",
                        rs.getString("name"),
                        rs.getString("nim"),
                        ""
                );
                
                Course course = new Course(
                        rs.getString("code"),
                        rs.getString("courseName"),
                        rs.getInt("SKS")
                );
                
                Lecturer lecturer = new Lecturer(
                        "",
                        rs.getString("lecturerName"),
                        rs.getString("nidn"),
                        rs.getString("expertise")
                );
                
                KRS krs = new KRS(
                        rs.getInt("idKRS"),
                        student,
                        course,
                        lecturer,
                        rs.getDouble("nilai")
                );
                dataKRS.add(krs);
            }
        
        }catch (SQLException e) {
            e.printStackTrace();
        }

        return dataKRS;
    }
    
    public int update(KRS krs, int idKRS){
        
        try {
            String sql = "UPDATE krs SET NIM=?, kodeMK=?, nidn=?, nilai=? WHERE idKRS=?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, krs.getStudent().getNim());
            stmt.setString(2, krs.getCourse().getCode());
            stmt.setString(3, krs.getLecturer().getNidn());
            stmt.setDouble(4, krs.getScore());
            stmt.setInt(5, idKRS);

            stmt.executeUpdate();

            return 1;

        } catch(SQLException e){

            e.printStackTrace();
            return 0;
        }
    }
    
    public int delete(int idKRS){

        try {

            String sql = "DELETE FROM krs WHERE idKRS=?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setInt(1, idKRS);

            stmt.executeUpdate();

            return 1;

        } catch(SQLException e){
            e.printStackTrace();
            return 0;
        }
    }
    
    public List<KRS> search(String keyword){
        
        List<KRS> list = new ArrayList<>();
        
        try{
            
            String sql =
                "SELECT k.idKRS, " +
                "s.idCard, s.nim, s.name, s.studyProgram, " +
                "c.code, c.courseName, c.SKS, " +
                "l.idCard AS lecturerIdCard, l.nidn, l.name AS lecturerName, l.expertise, " +
                "k.nilai " +
                "FROM krs k " +
                "JOIN students s ON k.NIM = s.nim " +
                "JOIN course c ON k.kodeMK = c.code " +
                "JOIN lecturer l ON k.nidn = l.nidn " +
                "WHERE s.nim LIKE ? OR s.name LIKE ?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1,"%"+keyword+"%");
            stmt.setString(2,"%"+keyword+"%");

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                
                Student student = new Student(
                        rs.getString("idCard"),
                        rs.getString("name"),
                        rs.getString("nim"),
                        rs.getString("studyProgram")
                );
                
                Course course = new Course(
                        rs.getString("code"),
                        rs.getString("courseName"),
                        rs.getInt("SKS")
                );
                
                Lecturer lecturer = new Lecturer(
                        rs.getString("lecturerIdCard"),
                        rs.getString("lecturerName"),
                        rs.getString("nidn"),
                        rs.getString("expertise")
                );

                KRS krs = new KRS(
                        rs.getInt("idKRS"),
                        student,
                        course,
                        lecturer,
                        rs.getDouble("nilai")
                );

                list.add(krs);
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
        
        return list;
    }
}
