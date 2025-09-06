package com.example.imagelist;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class ImageViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
    ImageView ivImage;
    TextView tvTitle;
    int[] imgs;
    public ImageViewHolder(@NonNull View itemView, int[] im) {
        super(itemView);
        ivImage = itemView.findViewById(R.id.idIvImage);
        tvTitle = itemView.findViewById(R.id.idTvTitle);

        imgs = im;

        itemView.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        int id = getAdapterPosition();
        Toast.makeText(itemView.getContext(), "Hello " + id, Toast.LENGTH_SHORT).show();

        Intent i = new Intent(view.getContext(),DisplayImageActivity.class);
        int resId = imgs[id];
        i.putExtra("IMAGE_RES_ID", resId);
        Context c =  view.getContext();
        c.startActivity(i);
    }
}
