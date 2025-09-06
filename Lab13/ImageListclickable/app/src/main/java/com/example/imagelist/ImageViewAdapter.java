package com.example.imagelist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class ImageViewAdapter extends RecyclerView.Adapter<ImageViewHolder> {

    int[] imgs;

    public ImageViewAdapter(int[] im) {
        imgs = im;

    }
    @NonNull
    @Override
    public ImageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater li;
        li = LayoutInflater.from(parent.getContext());
        View v = li.inflate(R.layout.image_item_layout,parent,false);
        ImageViewHolder ivh = new ImageViewHolder(v,imgs);
        return ivh;
    }

    @Override
    public void onBindViewHolder(@NonNull ImageViewHolder holder, int position) {
        holder.ivImage.setImageResource(imgs[position]);
        holder.tvTitle.setText("Image: " + position);
    }

    @Override
    public int getItemCount() {
        return imgs.length;
    }
}
