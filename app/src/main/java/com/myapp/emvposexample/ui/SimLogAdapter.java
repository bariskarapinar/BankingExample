package com.myapp.emvposexample.ui;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.myapp.emvposexample.R;

import java.util.ArrayList;
import java.util.List;

/**
 * Educational UI Adapter: RecyclerView Adapter for End-to-End Simulation Trace Logs.
 *
 * <p>Renders real-time trace log lines with syntax highlighting for APDU TX/RX commands,
 * ISO 8583 0200/0210 fields, stage header banners, and final approval results.</p>
 *
 * @author Android UI & Adapters Group
 */
public class SimLogAdapter extends RecyclerView.Adapter<SimLogAdapter.ViewHolder> {

    private final List<String> logs = new ArrayList<>();

    /**
     * Updates adapter dataset with a new list of simulation trace log lines.
     *
     * @param newLogs List of log trace strings.
     */
    public void setLogs(List<String> newLogs) {
        logs.clear();
        if (newLogs != null) {
            logs.addAll(newLogs);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Step 1: Inflate simulation log item view
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_sim_log, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // Step 2: Retrieve log line string
        String line = logs.get(position);
        holder.tvLogLine.setText(line);

        // Step 3: Apply dynamic syntax highlighting based on log line type
        if (line.startsWith("===") || line.startsWith("---")) {
            holder.tvLogLine.setTextColor(Color.parseColor("#0284C7")); // Stage Header Banner
            holder.tvLogLine.setTextSize(12);
        } else if (line.contains("APDU TX:")) {
            holder.tvLogLine.setTextColor(Color.parseColor("#2563EB")); // Outbound APDU Command (Royal Blue)
        } else if (line.contains("APDU RX:")) {
            holder.tvLogLine.setTextColor(Color.parseColor("#059669")); // Inbound APDU Response (Emerald Green)
        } else if (line.contains("APPROVED") || line.contains("SUCCESSFUL")) {
            holder.tvLogLine.setTextColor(Color.parseColor("#16A34A")); // Transaction Approval (Green)
        } else if (line.contains("Field ")) {
            holder.tvLogLine.setTextColor(Color.parseColor("#475569")); // ISO 8583 Field Data (Slate Grey)
        } else {
            holder.tvLogLine.setTextColor(Color.parseColor("#0F172A")); // Default Log Text (Dark Charcoal)
        }
    }

    @Override
    public int getItemCount() {
        return logs.size();
    }

    /**
     * ViewHolder caching UI widgets for simulation log item views.
     */
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvLogLine;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvLogLine = itemView.findViewById(R.id.tvLogLine);
        }
    }
}
