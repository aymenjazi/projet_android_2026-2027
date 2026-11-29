package org.sem31.voisinage.views.fragments;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import org.jspecify.annotations.Nullable;
import org.sem31.voisinage.R;
import org.sem31.voisinage.controllers.LocalisationController;
import org.sem31.voisinage.controllers.PhotoAnnonceController;
import org.sem31.voisinage.controllers.UserController;
import org.sem31.voisinage.models.Localisation;
import org.sem31.voisinage.models.User;
import org.sem31.voisinage.views.activities.DemandeActivity;
import org.sem31.voisinage.views.recyclerViewsAdapters.ViewPagerAdapter;

import java.util.List;

public class FragmentDetailAnnonce extends Fragment {
    TextView tvCategorieDetail, tvTitreDetail,tvPrixDetail,tvTransactionDetail,tvEtatObjetDetail,tvDescriptionDetail,tvLocalisationDetail,tvDatePublicationDetail,tvPossedePar,tvDisponibiliteDetail,tvIdAnnonceDetail;
    ViewPager2 affichage_photo;
    com.google.android.material.button.MaterialButton bouton;
    int id_annonce;
    public class findPhotosAnnonces extends AsyncTask<Integer,Integer, List<String>>{
        @Override
        protected void onPostExecute(List<String> strings) {
            ViewPagerAdapter adapter=new ViewPagerAdapter(strings,getActivity().getApplicationContext());
            affichage_photo.setAdapter(adapter);
        }

        @Override
        protected List<String> doInBackground(Integer... integers) {
            Log.i("hello","à la recherche de photos");
            PhotoAnnonceController photoAnnonceController=new PhotoAnnonceController();
            List<String> photos=photoAnnonceController.getPhotosAnnonceByAnnonceId(integers[0]);
            return photos;
        }
    }
    public FragmentDetailAnnonce() {
        // Required empty public constructor
    }
    public void remplir(int id,String titre,String description,String libelle,String prix,String typeTransaction,String disponibilite,String date_publication,String etatObjet,String localisation,String owner){
        this.tvIdAnnonceDetail.setText(String.valueOf(id));
        this.tvTitreDetail.setText(titre);
        this.tvDescriptionDetail.setText(description);
        this.tvCategorieDetail.setText(libelle);
        this.tvPrixDetail.setText(prix);
        this.tvTransactionDetail.setText(typeTransaction);
        this.tvEtatObjetDetail.setText(etatObjet);
        this.tvDisponibiliteDetail.setText(disponibilite);
        this.tvDatePublicationDetail.setText(date_publication);
        tvLocalisationDetail.setText(localisation);
        tvPossedePar.setText(owner);
        this.id_annonce=id;
        findPhotosAnnonces pt=new findPhotosAnnonces();
        pt.execute(id);
        bouton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(getActivity().getApplicationContext(), DemandeActivity.class);
                i.putExtra("annonce_id",id_annonce);
                startActivity(i);
            }
        });
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.i("hello","creation de fragment detail");
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v=inflater.inflate(R.layout.fragment_detail_annonce, container, false);
        tvTitreDetail=v.findViewById(R.id.tvTitreDetail);
        tvDescriptionDetail=v.findViewById(R.id.tvDescriptionDetail);
        tvPrixDetail=v.findViewById(R.id.tvPrixDetail);
        tvTransactionDetail=v.findViewById(R.id.tvTransactionDetail);
        tvEtatObjetDetail=v.findViewById(R.id.tvEtatObjetDetail);
        tvLocalisationDetail=v.findViewById(R.id.tvLocalisationDetail);
        tvDatePublicationDetail=v.findViewById(R.id.tvDatePublicationDetail);
        tvPossedePar=v.findViewById(R.id.tvPossedePar);
        tvCategorieDetail=v.findViewById(R.id.tvCategorieDetail);
        tvDisponibiliteDetail=v.findViewById(R.id.tvDisponibiliteDetail);
        tvIdAnnonceDetail=v.findViewById(R.id.tvIdAnnonceDetail);
        affichage_photo=v.findViewById(R.id.viewPagerPhotosDetail);
        bouton=v.findViewById(R.id.btnDemandeAnnonce);
        return v;
    }

    @Override
    public void onResume() {
        super.onResume();
        Log.i("hello","fragment detail is running");
    }
}