/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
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
public class LecturerDAO {
    private Connection connection;

    public LecturerDAO() {
        try {
            connection = DBConnection.getConnection();
        } catch(SQLException ex) {
            Logger.getLogger(LecturerDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public int create(Lecturer lecturer){
        
        try{
            
            String sql =
            "INSERT INTO lecturer(name,nidn,expertise) VALUES(?,?,?)";

            PreparedStatement stmt =
                    connection.prepareStatement(sql);

            stmt.setString(1, lecturer.getName());
            stmt.setString(2, lecturer.getNidn());
            stmt.setString(3, lecturer.getExpertise());

            stmt.executeUpdate();

            return 1;
            
        }catch(SQLException e){
            
            e.printStackTrace();
            return 0;
        }
    }
    
    public List<Lecturer> getLecturer(){
        
        List<Lecturer> lecturer = new ArrayList<>();
        
        try{
            
            String sql = "SELECT * FROM lecturer";
            PreparedStatement stmt = connection.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                
                String idCard = rs.getString("idCard");
                String name = rs.getString("name");
                String nidn = rs.getString("nidn");
                String expertise = rs.getString("expertise");

                lecturer.add(
                        new Lecturer(
                        idCard,
                        name,
                        nidn,
                        expertise
                    )
                );
            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return lecturer;
    }
    
    public int update(Lecturer lecturer, String idCard) {
        
        try {
            
            String sql = "UPDATE lecturer SET nidn=?, name=?, expertise=? WHERE idCard=?";
            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, lecturer.getNidn());
            stmt.setString(2, lecturer.getName());
            stmt.setString(3, lecturer.getExpertise());
            stmt.setString(4, idCard);

            stmt.executeUpdate();

            return 1;
        
        } catch(SQLException e) {
            
            e.printStackTrace();
            return 0;
        }
    }
    
    public int delete(String idCard) {
        
        try {
            
            String sql = "DELETE FROM lecturer WHERE idCard=?";
            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, idCard);

            stmt.executeUpdate();

            return 1;
        
        } catch(SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public Lecturer getByNIDN(String nidn){
        
        try{
            
            String sql = "SELECT * FROM lecturer WHERE nidn=?";

            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, nidn);

            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                
                return new Lecturer(
                        rs.getString("idCard"),
                        rs.getString("name"),
                        rs.getString("nidn"),
                        rs.getString("expertise")
                );

            }
        
        }catch(SQLException e){
            e.printStackTrace();
        }
        
        return null;
    }
    
    public List<Lecturer> search(String keyword){
        
        List<Lecturer> list = new ArrayList<>();
        
        try{
            
            String sql = "SELECT * FROM lecturer "
                   + "WHERE nidn LIKE ? "
                   + "OR name LIKE ? "
                   + "OR expertise LIKE ?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, "%" + keyword + "%");
            stmt.setString(2, "%" + keyword + "%");
            stmt.setString(3, "%" + keyword + "%");

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                
                Lecturer lecturer = new Lecturer(
                        rs.getString("idCard"),
                        rs.getString("name"),
                        rs.getString("nidn"),
                        rs.getString("expertise")
                );
                
                list.add(lecturer);
            }
        
        }catch(SQLException e){
            e.printStackTrace();
        }
        
        return list;
    }
}
