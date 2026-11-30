package org.sem31.voisinage.views.fragments;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.Toast;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.sem31.voisinage.R;
import org.sem31.voisinage.controllers.AnnonceController;
import org.sem31.voisinage.models.Annonce;
import org.sem31.voisinage.views.activities.ConsultationActivity;
import org.sem31.voisinage.views.interfaces.OnItemClickedListener;
import org.sem31.voisinage.views.recyclerViewsAdapters.recyclerViewAdapterForItemAnnonce;

import java.util.List;

public class FragmentAffichageAnnonce extends Fragment {
    ProgressBar progressBar;
    RecyclerView liste_dynamique;

    public FragmentAffichageAnnonce() {
        // Required empty public constructor
    }
    @Override
    public void onResume() {
        super.onResume();
        Log.i("hello","fragment affichage is running");
        getAnnonceTask task = new getAnnonceTask();
        task.execute();
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v=inflater.inflate(R.layout.fragment_affichage_annonce, container, false);
        progressBar=v.findViewById(R.id.progressBarAnnonces);
        liste_dynamique=v.findViewById(R.id.recyclerViewAnnonces);
        return v;

    }
    public class getAnnonceTask extends AsyncTask<Void,Integer, List<Annonce>> {
        @Override
        protected void onPreExecute() {
            progressBar.setVisibility(View.VISIBLE);
            progressBar.setProgress(0);
        }
        @Override
        protected void onPostExecute(List<Annonce> annonces) {
            progressBar.setProgress(100);
            progressBar.setVisibility(View.INVISIBLE);
            if(!annonces.isEmpty()){
                Toast.makeText(getActivity().getApplicationContext(),"Annonces were successfully retrieved from database",Toast.LENGTH_SHORT).show();
                recyclerViewAdapterForItemAnnonce adapter=new recyclerViewAdapterForItemAnnonce(annonces,(OnItemClickedListener) getActivity());
                LinearLayoutManager manager=new LinearLayoutManager(getActivity().getApplicationContext(),LinearLayoutManager.VERTICAL,false);
                liste_dynamique.setLayoutManager(manager);
                liste_dynamique.setAdapter(adapter);
            }
            else{
                Toast.makeText(getActivity().getApplicationContext(),"An internal error has occured while retriving annonces from backend app",Toast.LENGTH_SHORT).show();
            }
        }
        @Override
        protected void onProgressUpdate(Integer... values) {
            progressBar.setProgress(values[0]);
        }

        @Override
        protected List<Annonce> doInBackground(Void... voids) {
            Log.i("hello","retieving annonces from database");
            AnnonceController ac=new AnnonceController();
            List<Annonce> annonces=ac.getAnnonces();
            for(int i=0;i<annonces.size();i++){
                Log.i("hello",annonces.get(i).toString());
            }
            return annonces;
        }
    }
}