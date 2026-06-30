/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.List;
import model.Lecturer;
import dao.LecturerDAO;

/**
 *
 * @author OSSI
 */

public class LecturerController {

    private LecturerDAO lecturerDAO = new LecturerDAO();

    public int create(Lecturer lecturer) {

        if (lecturer.getName().trim().isEmpty()
                || lecturer.getNidn().trim().isEmpty()
                || lecturer.getExpertise().trim().isEmpty()) {
            return 0;
        }

        if (lecturer.getNidn().length() < 3) {
            return 0;
        }

        return lecturerDAO.create(lecturer);
    }

    public List<Lecturer> getLecturer() {
        return lecturerDAO.getLecturer();
    }

    public int update(Lecturer lecturer, String idCard) {

        if (lecturer.getName().trim().isEmpty()
                || lecturer.getNidn().trim().isEmpty()
                || lecturer.getExpertise().trim().isEmpty()) {
            return 0;
        }

        return lecturerDAO.update(lecturer, idCard);
    }

    public int delete(String idCard) {

        if (idCard == null || idCard.trim().isEmpty()) {
            return 0;
        }

        return lecturerDAO.delete(idCard);
    }

    public List<Lecturer> search(String keyword) {

        if (keyword == null) {
            keyword = "";
        }

        return lecturerDAO.search(keyword.trim());
    }
}