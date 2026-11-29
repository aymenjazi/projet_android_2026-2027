package org.sem31.voisinage.models;

import org.json.JSONObject;

import java.util.List;

public class Localisation {

    private int id ;
    private String ville;
    private String quartier;
    private String latitude ;
    private String longitude;
    private List<Annonce> annonces;

    public List<Annonce> getAnnonces() {
        return annonces;
    }

    public void setAnnonces(List<Annonce> annonces) {
        this.annonces = annonces;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getQuartier() {
        return quartier;
    }

    public void setQuartier(String quartier) {
        this.quartier = quartier;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }
    public JSONObject toJSON() {
        JSONObject objet = new JSONObject();
        try {
            objet.put("id", id);
            objet.put("ville", ville);
            objet.put("quartier", quartier);
            objet.put("longitude", longitude);
            objet.put("altitude", latitude);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return objet;
    }


}
