package com.myapp.emvposexample.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.myapp.emvposexample.R;
import com.myapp.emvposexample.emv.TlvElement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Educational UI Adapter: RecyclerView Adapter for BER-TLV Tree Nodes.
 *
 * <p>Binds parsed BER-TLV tree elements to list card views. Formats tag hex badges,
 * length headers, hex payloads, and step-by-step bitmask explanation cards.</p>

 * @author Android UI & Adapters Group
 */
public class TlvAdapter extends RecyclerView.Adapter<TlvAdapter.ViewHolder> {

    private final List<TlvElement> elements = new ArrayList<>();

    /**
     * Updates adapter dataset with a new list of BER-TLV tree nodes and flattens constructed children.
     *
     * @param newElements Top-level BER-TLV element list.
     */
    public void setElements(List<TlvElement> newElements) {
        elements.clear();
        if (newElements != null) {
            flattenAndAdd(newElements, 0);
        }
        notifyDataSetChanged();
    }

    /**
     * Flattens nested constructed BER-TLV child nodes into a linear list for RecyclerView rendering.
     */
    private void flattenAndAdd(List<TlvElement> list, int depth) {
        for (TlvElement elem : list) {
            elements.add(elem);
            if (elem.getChildren() != null && !elem.getChildren().isEmpty()) {
                flattenAndAdd(elem.getChildren(), depth + 1);
            }
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Step 1: Inflate BER-TLV item card view
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_tlv_node, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // Step 2: Retrieve BER-TLV element model
        TlvElement elem = elements.get(position);

        // Step 3: Bind Tag Hex badge, Name, Length, and Hex value payload
        holder.tvTagHex.setText(elem.getTagHex());
        holder.tvTagName.setText(elem.getEmvTag().getName());
        holder.tvTagLen.setText(String.format(Locale.US, "%d Bytes", elem.getLength()));
        holder.tvTagValHex.setText(elem.getValueHex());

        // Step 4: Render technical explanation card if available (e.g. TVR/AIP bitmask breakdown)
        String exp = elem.getExplanation();
        if (exp != null && !exp.trim().isEmpty()) {
            holder.tvExplanation.setVisibility(View.VISIBLE);
            holder.tvExplanation.setText(exp);
        } else {
            holder.tvExplanation.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return elements.size();
    }

    /**
     * ViewHolder caching UI widgets for BER-TLV item cards.
     */
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTagHex, tvTagName, tvTagLen, tvTagValHex, tvExplanation;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTagHex = itemView.findViewById(R.id.tvTagHex);
            tvTagName = itemView.findViewById(R.id.tvTagName);
            tvTagLen = itemView.findViewById(R.id.tvTagLen);
            tvTagValHex = itemView.findViewById(R.id.tvTagValHex);
            tvExplanation = itemView.findViewById(R.id.tvExplanation);
        }
    }
}
