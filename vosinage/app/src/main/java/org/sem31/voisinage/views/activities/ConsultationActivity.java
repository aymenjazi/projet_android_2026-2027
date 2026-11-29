package org.sem31.voisinage.views.activities;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.sem31.voisinage.R;
import org.sem31.voisinage.controllers.AnnonceController;
import org.sem31.voisinage.models.Annonce;
import org.sem31.voisinage.views.fragments.FragmentAffichageAnnonce;
import org.sem31.voisinage.views.fragments.FragmentDetailAnnonce;
import org.sem31.voisinage.views.interfaces.OnItemClickedListener;
import org.sem31.voisinage.views.recyclerViewsAdapters.recyclerViewAdapterForItemAnnonce;

import java.util.ArrayList;
import java.util.List;

public class ConsultationActivity extends AppCompatActivity implements OnItemClickedListener {
    FragmentAffichageAnnonce fragmentAffichageAnnonce;
    FragmentDetailAnnonce fragmentDetailAnnonce;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.consultation_activity);
        fragmentAffichageAnnonce=new FragmentAffichageAnnonce();
        FragmentManager manager= getSupportFragmentManager();
        FragmentTransaction transaction=manager.beginTransaction();
        if(findViewById(R.id.fragmentContainerView4)!=null){
            fragmentDetailAnnonce=new FragmentDetailAnnonce();
            transaction.add(R.id.fragmentContainerView2,fragmentAffichageAnnonce);
            transaction.add(R.id.fragmentContainerView4,fragmentDetailAnnonce);
            transaction.commit();
        }
        else{
            transaction.add(R.id.fragmentContainerView,fragmentAffichageAnnonce);
            transaction.commit();
        }
    }
    @Override
    public void OnItemClicked(Annonce a) {
        if(findViewById(R.id.fragmentContainerView4)==null){
            Intent i=new Intent(ConsultationActivity.this,DetailAnnonceActivity.class);
            i.putExtra("id_annonce",a.getId());
            i.putExtra("titre_annonce",a.getTitre());
            i.putExtra("description_annonce",a.getDescription());
            i.putExtra("type_transaction_annonce",a.getType_transaction());
            i.putExtra("prix",a.getPrix());
            i.putExtra("etat_objet",a.getEtat_objet());
            i.putExtra("disponibilite",a.getDisponibilite());
            i.putExtra("annonce_owner",a.getU().getId());
            i.putExtra("localisation",a.getLocalisation().getVille()+"/"+a.getLocalisation().getQuartier());
            i.putExtra("categorie",a.getC().getLibelle());
            i.putExtra("date_publication_annonce",a.getDate_publication());
            i.putExtra("owner",a.getU().getPrenom()+" "+a.getU().getNom());
            startActivity(i);
        }
        else{
            String location=a.getLocalisation().getVille()+"/"+a.getLocalisation().getLatitude();
            String owner=a.getU().getPrenom()+" "+a.getU().getNom();
            fragmentDetailAnnonce.remplir(a.getId(),a.getTitre(),a.getDescription(),a.getC().getLibelle(),a.getPrix(),a.getType_transaction(),a.getDisponibilite(),a.getDate_publication(),a.getEtat_objet(),location,owner);
        }

    }
}