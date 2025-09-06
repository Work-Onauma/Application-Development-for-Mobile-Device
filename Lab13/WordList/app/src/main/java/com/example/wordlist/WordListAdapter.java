package com.example.wordlist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.LinkedList;

public class WordListAdapter extends RecyclerView.Adapter<WordListAdapter.WordViewHolder> {
    LinkedList<String> list;
    LayoutInflater li;

    public WordListAdapter(LinkedList<String> data, Context context) {
        list = data;
        li = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public WordViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate layout ให้คืนค่าเป็น View ก่อน
        View itemView = li.inflate(R.layout.word_item_layout, parent, false);
        return new WordViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull WordViewHolder holder, int position) {
        holder.tvWordItem.setText(list.get(position));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    // Inner class
    public static class WordViewHolder extends RecyclerView.ViewHolder {
        TextView tvWordItem;

        public WordViewHolder(@NonNull View itemView) {
            super(itemView);
            tvWordItem = itemView.findViewById(R.id.idTvWordItem);
        }
    }
}
