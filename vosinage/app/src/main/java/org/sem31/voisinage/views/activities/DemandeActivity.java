package org.sem31.voisinage.views.activities;

import android.content.AsyncQueryHandler;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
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
    com.google.android.material.textfield.TextInputEditText dateDebut,dateFin,textField;
    LinearLayout layout;
    TextView annonceId;
    Annonce a;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.demande_activity_layout);
        dateDebut=findViewById(R.id.etDateDebutDemande);
        dateFin=findViewById(R.id.etDateFinDemande);
        layout=findViewById(R.id.layoutDatesDemande);
        textField=findViewById(R.id.etMessageDemande);
        annonceId=findViewById(R.id.tvIdAnnonceDemande);
        Intent i=getIntent();
        int annonce_id=i.getIntExtra("annonce_id",0);
        annonceId.setText(String.valueOf(annonce_id));
        SettleDemand t=new SettleDemand();
        t.execute(annonce_id);
    }
    public void envoyerDemande(View v){
        Demande d=new Demande();
        d.setA(a);
        Log.i("hello",a.getType_transaction());
        if(!a.getType_transaction().equals("VENTE")){
            Log.i("hello","adapting datedebut");
            d.setDateDebut(LocalDateTime.parse(dateDebut.getText().toString()));
            Log.i("hello","adapting datefin");
            d.setDateFin(LocalDateTime.parse(dateFin.getText().toString()));
        }
        d.setMeesage(textField.getText().toString());
        d.setStatus("en cours");
        User u=new User();
        SharedPreferences sh=getSharedPreferences("session",MODE_PRIVATE);
        Log.i("hello",sh.getInt("id",0)+"");
        u.setId(sh.getInt("id",0));
        u.setNom(sh.getString("nom",""));
        u.setPrenom(sh.getString("prenom",""));
        u.setEmail(sh.getString("email",""));
        u.setMotDePasseHash(sh.getString("password",""));
        u.setPhoto(sh.getString("photo",""));
        u.setTelephone(sh.getString("telephone",""));
        u.setRole(sh.getString("role",""));
        u.setLogin(sh.getString("login",""));
        d.setU(u);
        EnvoiDemande ed=new EnvoiDemande();
        ed.execute(d);

    }
    public class SettleDemand extends AsyncTask<Integer,Integer,Annonce>{
        @Override
        protected void onPostExecute(Annonce annonce) {
            Log.i("hello","Annonce is successfully retrieved");
            Log.i("hello",annonce.toString());
            a=annonce;
            if(!annonce.getType_transaction().equals("VENTE")){
                layout.setVisibility(View.VISIBLE);
            }
            /*
            EnvoiDemande task=new EnvoiDemande();
            task.execute(d);*/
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