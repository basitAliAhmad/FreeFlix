package com.asdevelopers.freeflix.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.asdevelopers.freeflix.R;

import java.util.ArrayList;

public class BrowseAdapter extends RecyclerView.Adapter<BrowseAdapter.ViewHolder> {

    private ArrayList<String> array;

    public BrowseAdapter(ArrayList<String> array) {
        this.array = array;
    }

    @NonNull
    @Override
    public BrowseAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.tv_show_item, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull BrowseAdapter.ViewHolder holder, int position) {
        String text = array.get(position);

        holder.text.setText(text);
    }

    @Override
    public int getItemCount() {
        return array.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public EditText text;

        public ViewHolder(View viewHolder) {
            super(viewHolder);

            text = viewHolder.findViewById(R.id.tv_show_name);

        }
    }
}
