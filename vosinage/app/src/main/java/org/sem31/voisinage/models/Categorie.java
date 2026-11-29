package org.sem31.voisinage.models;

import org.json.JSONObject;

import java.util.List;

public class Categorie {

    private int id;
    private String libelle;
    private List<Annonce> annonces;

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<Annonce> getAnnonces() {
        return annonces;
    }

    public void setAnnonces(List<Annonce> annonces) {
        this.annonces = annonces;
    }
    public JSONObject toJSON() {
        JSONObject objet = new JSONObject();
        try {
            objet.put("id", id);
            objet.put("libelle", libelle);
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return objet;
    }
}
