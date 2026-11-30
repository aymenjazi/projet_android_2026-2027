package org.sem31.voisinage.controllers;

import android.util.Log;

import org.json.JSONObject;
import org.sem31.voisinage.models.Annonce;
import org.sem31.voisinage.models.Demande;
import org.sem31.voisinage.models.User;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

public class DemandeController {
    public boolean insertDemand(Demande d){
        URL l = null;
        try {
            Log.i("hello","inserting....");
            JSONObject objet=new JSONObject();
            objet.put("annonce",d.getA().toJSON());
            objet.put("u",d.getU().toJSON());
            if(d.getA().getType_transaction().equals("vente")){
                objet.put("dateDebut",d.getDateDebut());
                objet.put("dateFin",d.getDateFin());
            }
            objet.put("message",d.getMeesage());
            String chaine=objet.toString();
            Log.i("hello",chaine);
            l = new URL("http://192.168.100.132:8000/demande/insert_demande");
            HttpURLConnection c = (HttpURLConnection) l.openConnection();
            c.setRequestMethod("POST");
            c.setRequestProperty("Content-Type", "application/json;charset=UTF-8");
            c.setRequestProperty("Accept", "application/json");
            c.setDoOutput(true);
            OutputStream envoi = c.getOutputStream();
            byte[] input = chaine.getBytes(StandardCharsets.UTF_8);
            envoi.write(input, 0, input.length);
            int reponse = c.getResponseCode();
            Log.i("hello",String.valueOf(reponse)+"\n"+c.getResponseMessage());
            if (reponse != 200) {
                InputStream s=c.getErrorStream();
                BufferedReader reader = new BufferedReader(new InputStreamReader(s));
                StringBuilder result = new StringBuilder();
                String line = reader.readLine();
                while (line != null) {
                    result.append(line);
                    line = reader.readLine();
                }
                Log.i("hello",result.toString());
                return false;
            }
            else {
                return true;
            }
        }
        catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
