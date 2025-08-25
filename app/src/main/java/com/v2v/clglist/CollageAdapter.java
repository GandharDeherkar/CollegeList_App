package com.v2v.clglist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CollageAdapter extends RecyclerView.Adapter<CollageAdapter.CollageViewHolder> {

    private Context context;
    private List<com.v2v.clglist.Collage> list;

    public CollageAdapter(Context context, List<com.v2v.clglist.Collage> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public CollageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.collage_list, parent, false);
        return new CollageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CollageViewHolder holder, int position) {
        com.v2v.clglist.Collage collage = list.get(position);
        holder.name.setText(collage.getName());
        holder.location.setText(collage.getLocation());
    }

    @Override
    public int getItemCount() {
        return list != null ? list.size() : 0;
    }

    public static class CollageViewHolder extends RecyclerView.ViewHolder {
        TextView name, location;

        public CollageViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.collegeName);
            location = itemView.findViewById(R.id.collegeLocation);
        }
    }
}
