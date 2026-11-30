package org.sem31.voisinage.controllers;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;
import org.sem31.voisinage.models.Annonce;
import org.sem31.voisinage.models.Categorie;
import org.sem31.voisinage.models.Localisation;
import org.sem31.voisinage.models.User;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AnnonceController {

    public Annonce getAnnonceById(int id){
        Annonce a=new Annonce();
        URL url =null;
        try {
            Log.i("hello",String.valueOf(id));
            url = new URL("http://192.168.100.132:8000/annonce/"+String.valueOf(id)+"/get_annonce_by_id");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setDoInput(true);
            connection.connect();
            Log.i("hello",String.valueOf(connection.getResponseCode()));
            if (connection.getResponseCode() == HttpURLConnection.HTTP_OK) {
                Log.i("hello","ok");
                InputStream inputStream =connection.getInputStream();
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                StringBuilder result = new StringBuilder();
                String line = reader.readLine();
                while (line != null) {
                    result.append(line);
                    line = reader.readLine();
                }
                JSONObject objet=new JSONObject(result.toString());
                Log.i("hello",String.valueOf(objet.getInt("id")));
                a.setId(objet.getInt("id"));
                a.setDate_publication(objet.getString("datePublication"));
                a.setTitre(objet.getString("titre"));
                a.setEtat_objet(objet.getString("etatObjet"));
                a.setDescription(objet.getString("description"));
                a.setDisponibilite(objet.getString("disponibilite"));
                a.setType_transaction(objet.getString("typeTransaction"));
                a.setPrix(objet.getString("prix"));
                User u=new User();
                JSONObject objet_user=(JSONObject)objet.get("user");
                u.setId(objet_user.getInt("id"));
                u.setNom(objet_user.getString("nom"));
                u.setPrenom(objet_user.getString("prenom"));
                u.setEmail(objet_user.getString("email"));
                u.setLogin(objet_user.getString("login"));
                u.setMotDePasseHash(objet_user.getString("motDePasseHash"));
                u.setTelephone(objet_user.getString("telephone"));
                u.setPhoto(objet_user.getString("photo"));
                u.setRole(objet_user.getString("role"));
                a.setU(u);
                Categorie c=new Categorie();
                JSONObject objet_categorie=(JSONObject)objet.get("categorie");
                c.setId(objet_categorie.getInt("id"));
                c.setLibelle(objet_categorie.getString("libelle"));
                a.setC(c);
                Localisation l=new Localisation();
                JSONObject objet_localisation=(JSONObject)objet.get("localisation");
                l.setId(objet_localisation.getInt("id"));
                l.setVille(objet_localisation.getString("ville"));
                l.setQuartier(objet_localisation.getString("quartier"));
                l.setLongitude(objet_localisation.getString("longitude"));
                l.setLatitude(objet_localisation.getString("latitude"));
                a.setLocalisation(l);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return a;
    }
    public List<Annonce> getAnnonces(){
       List<Annonce> annonces=new ArrayList<Annonce>();
        URL url =null;
        try {
            url = new URL("http://192.168.100.132:8000/annonce/get_annonces");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setDoInput(true);
            connection.connect();
            if (connection.getResponseCode() == HttpURLConnection.HTTP_OK) {
                InputStream inputStream = connection.getInputStream();
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                StringBuilder result = new StringBuilder();
                String line = reader.readLine();
                while (line != null) {
                    result.append(line);
                    line = reader.readLine();
                }
                Log.i("hello","result: \n"+result.toString());
                JSONArray jsonArray = new JSONArray(result.toString());
                Log.i("hello",String.valueOf(jsonArray.length()));
                for(int i=0;i<jsonArray.length();i++){
                    JSONObject objet=jsonArray.getJSONObject(i);
                    Log.i("hello",jsonArray.length()+"");
                    Log.i("hello",objet.toString());
                    Annonce a=new Annonce();
                    a.setId((int)objet.get("id"));
                    a.setDate_publication(objet.getString("datePublication"));
                    a.setTitre((String) objet.get("titre"));
                    a.setEtat_objet(objet.getString("etatObjet"));
                    a.setDescription(objet.getString("description"));
                    a.setDisponibilite(objet.getString("disponibilite"));
                    a.setType_transaction(objet.getString("typeTransaction"));
                    a.setPrix(objet.getString("prix"));
                    User u=new User();
                    JSONObject objet_user=(JSONObject)objet.get("user");
                    u.setId(objet_user.getInt("id"));
                    u.setNom(objet_user.getString("nom"));
                    u.setPrenom(objet_user.getString("prenom"));
                    u.setEmail(objet_user.getString("email"));
                    u.setLogin(objet_user.getString("login"));
                    u.setMotDePasseHash(objet_user.getString("motDePasseHash"));
                    u.setTelephone(objet_user.getString("telephone"));
                    u.setPhoto(objet_user.getString("photo"));
                    u.setRole(objet_user.getString("role"));
                    a.setU(u);
                    Categorie c=new Categorie();
                    JSONObject objet_categorie=(JSONObject)objet.get("categorie");
                    c.setId(objet_categorie.getInt("id"));
                    c.setLibelle(objet_categorie.getString("libelle"));
                    a.setC(c);
                    Localisation l=new Localisation();
                    JSONObject objet_localisation=(JSONObject)objet.get("localisation");
                    l.setId(objet_localisation.getInt("id"));
                    l.setVille(objet_localisation.getString("ville"));
                    l.setQuartier(objet_localisation.getString("quartier"));
                    l.setLongitude(objet_localisation.getString("longitude"));
                    l.setLatitude(objet_localisation.getString("latitude"));
                    a.setLocalisation(l);
                    URL url1=new URL("http://192.168.100.132:8000/photoAnnonce/"+String.valueOf(a.getId())+"/get_photoAnnonces");
                    HttpURLConnection connection1 = (HttpURLConnection) url1.openConnection();
                    connection1.setDoInput(true);
                    connection1.connect();
                    if (connection1.getResponseCode() == HttpURLConnection.HTTP_OK) {
                        InputStream inputStream1 = connection1.getInputStream();
                        BufferedReader reader1 = new BufferedReader(new InputStreamReader(inputStream1));
                        StringBuilder result1 = new StringBuilder();
                        String line1 = reader1.readLine();
                        while (line1 != null) {
                            result1.append(line1);
                            line1 = reader1.readLine();
                        }
                        JSONArray jsonArray1 = new JSONArray(result1.toString());
                        List<Bitmap> images_annonces=new ArrayList<Bitmap>();
                        for(int j=0;j<jsonArray1.length();j++){
                            URL url2=new URL("http://192.168.100.132:8000"+jsonArray1.getJSONObject(j).getString("urlPhoto"));
                            HttpURLConnection connection2 = (HttpURLConnection) url2.openConnection();
                            connection2.setDoInput(true);
                            connection2.connect();
                            if (connection2.getResponseCode() == HttpURLConnection.HTTP_OK) {
                                InputStream inputStream2 = connection2.getInputStream();
                                Bitmap bitmap = BitmapFactory.decodeStream(inputStream2);
                                images_annonces.add(bitmap);
                            }
                        }
                        a.setPhotos(images_annonces);
                        annonces.add(a);
                    }

                }
            }
            }catch (Exception e){
                e.printStackTrace();
            }
            return annonces;
    }
}
