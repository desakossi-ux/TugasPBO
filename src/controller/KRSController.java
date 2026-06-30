/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.List;
import model.KRS;
import dao.KRSDAO;

/**
 *
 * @author OSSI
 */
public class KRSController {
    
    private KRSDAO krsDAO = new KRSDAO();

    public int create(KRS krs) {
        
        if (krs == null) {
            return 0;
        }

        if (krs.getStudent() == null
                || krs.getCourse() == null
                || krs.getLecturer() == null) {
            return 0;
        }

        if (krs.getScore() < 0 || krs.getScore() > 100) {
            return 0;
        }

        return krsDAO.create(krs);
    }

    public List<KRS> getKRS() {
        return krsDAO.getKRS();
    }

    public int update(KRS krs, int idKRS) {

        if (krs == null) {
            return 0;
        }

        if (idKRS <= 0) {
            return 0;
        }

        if (krs.getScore() < 0 || krs.getScore() > 100) {
            return 0;
        }

        return krsDAO.update(krs, idKRS);
    }

    public int delete(int idKRS) {

        if (idKRS <= 0) {
            return 0;
        }

        return krsDAO.delete(idKRS);
    }

    public List<KRS> search(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return getKRS();
        }

        return krsDAO.search(keyword.trim());
    }
}