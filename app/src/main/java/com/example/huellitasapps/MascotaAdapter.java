package com.example.huellitasapps;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MascotaAdapter extends RecyclerView.Adapter<MascotaAdapter.ViewHolder> {

    private List<Mascota> listaMascotas;
    private OnMascotaClick listener;

    public interface OnMascotaClick {
        void onClick(Mascota mascota);
    }

    public MascotaAdapter(List<Mascota> listaMascotas, OnMascotaClick listener) {
        this.listaMascotas = listaMascotas;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_mascota, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Mascota mascota = listaMascotas.get(position);

        holder.txtNombre.setText(mascota.getNombre());
        holder.txtEspecie.setText(mascota.getEspecie());

        holder.txtEstado.setText("Estado: " + mascota.getEstado());

        switch (mascota.getEstado().toLowerCase()) {
            case "disponible":
                holder.txtEstado.setTextColor(android.graphics.Color.parseColor("#2E7D32"));
                break;

            case "en proceso":
                holder.txtEstado.setTextColor(android.graphics.Color.parseColor("#F57C00"));
                break;

            case "adoptado":
                holder.txtEstado.setTextColor(android.graphics.Color.parseColor("#1565C0"));
                break;

            default:
                holder.txtEstado.setTextColor(android.graphics.Color.DKGRAY);
                break;
        }

        holder.itemView.setOnClickListener(v -> {listener.onClick(mascota);
        });
    }

    @Override
    public int getItemCount() {
        return listaMascotas.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtNombre;
        TextView txtEspecie;
        TextView txtEstado;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtNombre = itemView.findViewById(R.id.txtNombre);
            txtEspecie = itemView.findViewById(R.id.txtEspecie);
            txtEstado = itemView.findViewById(R.id.txtEstado);
        }
    }
}