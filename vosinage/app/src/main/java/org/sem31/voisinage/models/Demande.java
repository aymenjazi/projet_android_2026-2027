package org.sem31.voisinage.models;

import java.time.LocalDateTime;

public class Demande {
    private int id ;
    private Annonce a;
    private User u;
    private LocalDateTime dateDebut;
    private LocalDateTime dateFin;
    private String meesage;
    private String status;
    private LocalDateTime dateDemande;

    public User getU() {
        return u;
    }

    public void setU(User u) {
        this.u = u;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMeesage() {
        return meesage;
    }

    public void setMeesage(String meesage) {
        this.meesage = meesage;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDateTime dateFin) {
        this.dateFin = dateFin;
    }

    public LocalDateTime getDateDemande() {
        return dateDemande;
    }

    public void setDateDemande(LocalDateTime dateDemande) {
        this.dateDemande = dateDemande;
    }

    public LocalDateTime getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDateTime dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Annonce getA() {
        return a;
    }

    public void setA(Annonce a) {
        this.a = a;
    }
}
