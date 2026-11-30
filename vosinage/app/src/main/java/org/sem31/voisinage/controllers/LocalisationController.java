package org.sem31.voisinage.controllers;

import org.json.JSONArray;
import org.json.JSONObject;
import org.sem31.voisinage.models.Localisation;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class LocalisationController {
    public Localisation getLocalisationById(int id){
        Localisation l=new Localisation();
        URL url =null;
        try {
            url = new URL("http://192.168.100.132:8000/localisation"+String.valueOf(id)+"/get_localisations");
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
                JSONArray jsonArray = new JSONArray(result.toString());
                JSONObject objet=jsonArray.getJSONObject(0);
                l.setId(objet.getInt("id"));
                l.setVille(objet.getString("ville"));
                l.setLongitude(objet.getString("longitude"));
                l.setLatitude(objet.getString("latitude"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return l;
    }
}
