package com.example.alambro_appdev;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.alambro_appdev.databinding.ItemStationCardBinding;
import java.util.ArrayList;
import java.util.List;

public class StationAdapter extends RecyclerView.Adapter<StationAdapter.StationViewHolder> {

    public interface OnStationClickListener {
        void onStationClick(Workstation station);
    }

    private final List<Workstation> items = new ArrayList<>();
    private final OnStationClickListener listener;

    public StationAdapter(OnStationClickListener listener) {
        this.listener = listener;
    }

    public void setItems(List<Workstation> newItems) {
        items.clear();
        if (newItems != null) {
            items.addAll(newItems);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public StationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemStationCardBinding rowBinding = ItemStationCardBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new StationViewHolder(rowBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull StationViewHolder holder, int position) {
        Workstation station = items.get(position);
        String status = station.getStatus();

        holder.binding.tvCardStationName.setText(station.getStationCode() + " • " + station.getLabRoom());
        holder.binding.tvCardStatus.setText("Status: " + status);
        holder.binding.tvCardNote.setText(station.getIssueNote());

        int statusColor;
        if ("Ready".equalsIgnoreCase(status)) {
            statusColor = android.graphics.Color.parseColor("#2E7D32");
        } else if ("Needs Check".equalsIgnoreCase(status)) {
            statusColor = android.graphics.Color.parseColor("#EF6C00");
        } else if ("Issue Logged".equalsIgnoreCase(status)) {
            statusColor = android.graphics.Color.parseColor("#C62828");
        } else {
            statusColor = holder.binding.tvCardNote.getCurrentTextColor(); // Fallback
        }

        holder.binding.tvCardStatus.setTextColor(statusColor);
        holder.itemView.setOnClickListener(v -> listener.onStationClick(station));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class StationViewHolder extends RecyclerView.ViewHolder {
        final ItemStationCardBinding binding;

        StationViewHolder(ItemStationCardBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}