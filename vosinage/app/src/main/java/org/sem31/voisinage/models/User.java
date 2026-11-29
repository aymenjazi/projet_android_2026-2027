package org.sem31.voisinage.models;

import org.json.JSONObject;

import java.util.List;

public class User {
    private int id;
    private String nom ;
    private String prenom ;
    private String email;
    private String login ;
    private String motDePasseHash;
    private String telephone ;
    private String photo ;
    private String role;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    private List<Annonce> annonces;

    public List<Annonce> getAnnonces() {
        return annonces;
    }

    public void setAnnonces(List<Annonce> annonces) {
        this.annonces = annonces;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getMotDePasseHash() {
        return motDePasseHash;
    }

    public void setMotDePasseHash(String motDePasseHash) {
        this.motDePasseHash = motDePasseHash;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
    public JSONObject toJSON() {
        JSONObject objet = new JSONObject();
        try{
            objet.put("id", id);
            objet.put("nom", nom);
            objet.put("prenom", prenom);
            objet.put("email", email);
            objet.put("motDePasseHash",motDePasseHash);
            objet.put("login", login);
            objet.put("telephone", telephone);
            objet.put("photo", photo);
            objet.put("role", role);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return objet;
    }

}
