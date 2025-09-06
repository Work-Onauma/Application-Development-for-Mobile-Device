package com.example.wordlist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.LinkedList;

public class WordLIstAdapter extends  RecyclerView.Adapter<WordViewHolder>{

    LinkedList<String> list;
    LayoutInflater li;

    public WordLIstAdapter(LinkedList<String> data, Context c) {
        list = data;
        li = LayoutInflater.from(c);
    }

    @NonNull
    @Override
    public WordViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        TextView tvWord = (TextView) li.inflate(R.layout.word_item2_layout, parent, false);
        WordViewHolder wvh = new WordViewHolder(tvWord);
        return wvh;
    }

    @Override
    public void onBindViewHolder(@NonNull WordViewHolder holder, int position) {
        holder.tvWordItem.setText(list.get(position));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

}
