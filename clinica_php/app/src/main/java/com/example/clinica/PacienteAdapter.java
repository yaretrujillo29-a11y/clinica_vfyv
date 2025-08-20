package com.example.clinica;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PacienteAdapter extends RecyclerView.Adapter<PacienteAdapter.ViewHolder> {
    private List<Paciente> lista;

    public PacienteAdapter(List<Paciente> lista) {
        this.lista = lista;
    }

    @Override
    public PacienteAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_paciente, parent, false);
        return new ViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Paciente p = lista.get(position);
        holder.tvNombre.setText(p.nombre + " " + p.apellidos);
        holder.tvDetalles.setText("Edad: " + p.edad + ", Sexo: " + p.sexo);
        holder.tvContacto.setText("Contacto: " + p.contacto);
        holder.tvPadecimiento.setText("Padecimiento: " + p.padecimiento);
        holder.tvFolio.setText("Folio: " + p.folio);
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvDetalles, tvContacto, tvPadecimiento, tvFolio;

        public ViewHolder(View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombrePaciente);
            tvDetalles = itemView.findViewById(R.id.tvDetallesPaciente);
            tvContacto = itemView.findViewById(R.id.tvContactoPaciente);
            tvPadecimiento = itemView.findViewById(R.id.tvPadecimientoPaciente);
            tvFolio = itemView.findViewById(R.id.tvFolioPaciente);
        }
    }
}