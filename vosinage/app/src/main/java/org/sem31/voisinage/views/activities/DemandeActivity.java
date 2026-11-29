package org.sem31.voisinage.views.activities;

import android.content.AsyncQueryHandler;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.sem31.voisinage.R;
import org.sem31.voisinage.controllers.AnnonceController;
import org.sem31.voisinage.controllers.DemandeController;
import org.sem31.voisinage.models.Annonce;
import org.sem31.voisinage.models.Demande;
import org.sem31.voisinage.models.User;

import java.time.LocalDateTime;
import java.util.Objects;

public class DemandeActivity extends AppCompatActivity {
    int annonce_id;
    com.google.android.material.textfield.TextInputEditText dateDebut,dateFin,textField;
    TextView annonceId;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.demande_activity_layout);
        dateDebut=findViewById(R.id.etDateDebutDemande);
        dateFin=findViewById(R.id.etDateFinDemande);
        textField=findViewById(R.id.etMessageDemande);
        annonceId=findViewById(R.id.tvIdAnnonceDemande);
        Intent i=getIntent();
        annonce_id=i.getIntExtra("annonce_id",0);
        annonceId.setText(String.valueOf(annonce_id));
    }
    public void envoyerDemande(View v){
        SettleDemand d=new SettleDemand();
        d.execute(annonce_id);

    }
    public class SettleDemand extends AsyncTask<Integer,Integer,Annonce>{
        @Override
        protected void onPostExecute(Annonce annonce) {
            Log.i("hello","Annonce is successfully retrieved");
            Log.i("hello",annonce.toString());
            Demande d=new Demande();
            d.setA(annonce);
            Log.i("hello",annonce.getType_transaction());
            if(!annonce.getType_transaction().equals("vente")){
                Log.i("hello","adapting datedebut");
                d.setDateDebut(LocalDateTime.parse(dateDebut.getText().toString()));
                Log.i("hello","adapting datefin");
                d.setDateFin(LocalDateTime.parse(dateFin.getText().toString()));
            }
            d.setMeesage(textField.getText().toString());
            d.setStatus("en cours");
            User u=new User();
            u.setId(2);
            u.setNom("jazi");
            u.setPrenom("ahmed");
            u.setEmail("ahmed.jazi98@gmail.com");
            u.setMotDePasseHash("ahmedjezi2005");
            u.setPhoto("bib");
            u.setTelephone("55190307");
            u.setRole("client-serveur");
            u.setLogin("ahmed.jezi98");
            d.setU(u);
            EnvoiDemande task=new EnvoiDemande();
            task.execute(d);
        }
        @Override
        protected Annonce doInBackground(Integer... integers) {
            Log.i("hello","getting annonce");
            AnnonceController ac=new AnnonceController();
            Log.i("hello",integers[0].toString());
            Annonce a=ac.getAnnonceById(integers[0]);
            return a;
        }
    }
    public class EnvoiDemande extends AsyncTask<Demande,Integer,Boolean>{
        @Override
        protected void onPostExecute(Boolean aBoolean) {
            if(aBoolean){
                Toast.makeText(DemandeActivity.this,"demande effectuée avec succés",Toast.LENGTH_SHORT).show();
                finish();
            }
            else{
                Toast.makeText(DemandeActivity.this,"demande n'est pas effectuée",Toast.LENGTH_SHORT).show();

            }
        }

        @Override
        protected Boolean doInBackground(Demande... demandes) {
            Log.i("hello","sending demande");
            DemandeController dc=new DemandeController();
            Log.i("hello",demandes[0].getMeesage());
            return dc.insertDemand(demandes[0]);
        }
    }
}