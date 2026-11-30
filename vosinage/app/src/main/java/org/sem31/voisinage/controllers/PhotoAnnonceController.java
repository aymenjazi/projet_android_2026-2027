package org.sem31.voisinage.controllers;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;
import org.sem31.voisinage.models.User;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class PhotoAnnonceController {
    public List<String> getPhotosAnnonceByAnnonceId(int id){
        List<String> photos=new ArrayList<String>();
        URL url =null;
        try {
            url = new URL("http://192.168.100.132:8000/photoAnnonce/"+String.valueOf(id)+"/get_photoAnnonces");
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
                for(int i=0;i<jsonArray.length();i++){
                    JSONObject user_object=jsonArray.getJSONObject(i);
                    Log.i("hello",user_object.getString("urlPhoto"));
                    photos.add("http://192.168.1.11:8000"+user_object.getString("urlPhoto"));
                }
            }

        }catch (Exception e){
            e.printStackTrace();
        }
        return photos;
    }
}
