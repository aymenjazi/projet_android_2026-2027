package org.sem31.voisinage.views.activities;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import org.sem31.voisinage.R;
import org.sem31.voisinage.views.fragments.FragmentDetailAnnonce;

import java.util.ArrayList;

public class DetailAnnonceActivity extends AppCompatActivity {
    FragmentDetailAnnonce fragmentDetailAnnonce;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.detail_annonce_activity);
        FragmentManager manager= getSupportFragmentManager();
        FragmentTransaction transaction=manager.beginTransaction();
        fragmentDetailAnnonce=new FragmentDetailAnnonce();
        transaction.add(R.id.fragmentContainerView3,fragmentDetailAnnonce);
        transaction.commit();
        Log.i("hello","creation de l'activite detail");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i("hello","activite detail is running");
        Intent i=getIntent();
        int id= i.getIntExtra("id_annonce",0);
        String titre=i.getStringExtra("titre_annonce");
        String description=i.getStringExtra("description_annonce");
        String type_transaction=i.getStringExtra("type_transaction_annonce");
        String prix=i.getStringExtra("prix");
        String etatObjet=i.getStringExtra("etat_objet");
        String disponibilite=i.getStringExtra("disponibilite");
        String owner=i.getStringExtra("owner");
        String localisation=i.getStringExtra("localisation");
        String libelle=i.getStringExtra("categorie");
        String date_publication=i.getStringExtra("date_publication_annonce");
        fragmentDetailAnnonce.remplir(id,titre,description,libelle,prix,type_transaction,disponibilite,date_publication,etatObjet,localisation,owner);
    }

}