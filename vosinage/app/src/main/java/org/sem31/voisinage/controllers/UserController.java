package org.sem31.voisinage.controllers;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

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
import java.util.ArrayList;
import java.util.List;

public class UserController {
    public User getUserById(int id){
        User u=new User();
        URL url =null;
        try {
            url = new URL("http://192.168.100.132:8000/user/"+String.valueOf(id)+"/get_user");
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
                JSONObject user_object=jsonArray.getJSONObject(0);
                u.setNom(user_object.getString("nom"));
                u.setPrenom(user_object.getString("prenom"));
                u.setTelephone(user_object.getString("telephone"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return u;
    }
}
