package com.example.eventmanagement;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder> {
    private Context context;
    private List<DataClass> dataList;

    public MyAdapter(Context context, List<DataClass> dataList) {
        this.context = context;
        this.dataList = dataList;
    }

    public void setSearchList(List<DataClass> newDataList) {
        this.dataList = newDataList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.recycler_item, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        DataClass data = dataList.get(position);
        holder.eventImage.setImageResource(data.getDataImage());
        holder.eventName.setText(data.getDataTitle());
        holder.eventLocation.setText(data.getDataDesc());

        holder.eventCard.setOnClickListener(v -> {
            Intent intent;
            if ("Wedding".equals(data.getDataTitle())) {
                intent = new Intent(context, Wedding.class);
            } else if ("Birthday".equals(data.getDataTitle())) {
                intent = new Intent(context, Birthday.class);
            } else if ("Reception".equals(data.getDataTitle())) {
                intent = new Intent(context, Reception.class);
            }else if ("DjParty".equals(data.getDataTitle())) {
                intent = new Intent(context, DjParty.class);
            }else if ("Conference".equals(data.getDataTitle())) {
                intent = new Intent(context, Conference.class);
            }else if ("Concert".equals(data.getDataTitle())) {
                intent = new Intent(context, Concert.class);
            }else {
                intent = new Intent(context, Detailactivity.class);
                intent.putExtra("Image", data.getDataImage());
                intent.putExtra("Title", data.getDataTitle());
                intent.putExtra("Desc", data.getDataDesc());
            }
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return dataList.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        ImageView eventImage;
        TextView eventName, eventLocation;
        CardView eventCard;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            eventImage = itemView.findViewById(R.id.recImage);
            eventName = itemView.findViewById(R.id.recTitle);
            eventLocation = itemView.findViewById(R.id.recDesc);
            eventCard = itemView.findViewById(R.id.recCard);
        }
    }
}
