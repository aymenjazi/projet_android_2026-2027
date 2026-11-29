package org.sem31.voisinage.views.recyclerViewsAdapters;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.sem31.voisinage.R;

import java.util.List;
import com.bumptech.glide.Glide;

public class ViewPagerAdapter extends RecyclerView.Adapter<ViewPagerAdapter.viewholder>{
    List<String> photos;
    Context c;

    public ViewPagerAdapter(List<String> photos,Context c) {
        this.photos = photos;
        this.c=c;
    }

    @NonNull
    @Override
    public viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v= LayoutInflater.from(parent.getContext()).inflate(R.layout.viewpagermodel,parent,false);
        return new viewholder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull viewholder holder, int position) {
        String photo = photos.get(position);

        Glide.with(c)
                .load(photo)
                .centerCrop()
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_report_image)
                .into(holder.image);
    }

    @Override
    public int getItemCount() {
        return photos.size();
    }

    public class viewholder extends RecyclerView.ViewHolder{
        ImageView image;

        public viewholder(@NonNull View itemView) {
            super(itemView);
            image=itemView.findViewById(R.id.imgmodel);
        }
    }
}
