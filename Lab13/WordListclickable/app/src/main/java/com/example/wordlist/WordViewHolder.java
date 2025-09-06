package com.example.wordlist;

import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class WordViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener{
    TextView tvWordItem;
    public WordViewHolder(@NonNull View itemView) {
        super(itemView);
        tvWordItem = itemView.findViewById(R.id.idTvWordItem2);

        itemView.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int id =  getAdapterPosition();
        Toast.makeText(v.getContext(), "Hello " + id , Toast.LENGTH_SHORT).show();
    }
}
