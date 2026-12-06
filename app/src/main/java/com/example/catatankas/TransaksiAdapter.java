package com.example.catatankas;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class TransaksiAdapter extends RecyclerView.Adapter<TransaksiAdapter.ViewHolder> {

    private final List<Transaksi> items;

    public TransaksiAdapter(List<Transaksi> items) {
        this.items = items;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView tvJudul;
        final TextView tvNominal;

        public ViewHolder(@NonNull View view) {
            super(view);
            tvJudul = view.findViewById(R.id.tvItemJudul);
            tvNominal = view.findViewById(R.id.tvItemNominal);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.context())
                .inflate(R.layout.item_transaksi, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Transaksi item = items.get(position);
        String jenis = item.isPemasukan() ? "[Masuk]" : "[Keluar]";
        NumberFormat formatRp = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        holder.tvJudul.setText(jenis + " " + item.getKeterangan());
        holder.tvNominal.setText(formatRp.format(item.getNominal()));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}
