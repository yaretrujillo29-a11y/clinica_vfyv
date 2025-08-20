package com.example.clinica;

import android.content.Context;
import android.content.Intent;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PacientesdocAdapter extends RecyclerView.Adapter<PacientesdocAdapter.ViewHolder> {

    private List<Pacientedoc> listaPacientes;

    public PacientesdocAdapter(List<Pacientedoc> listaPacientes) {
        this.listaPacientes = listaPacientes;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_paciente_doc, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Pacientedoc p = listaPacientes.get(position);
        holder.tvNombre.setText(p.getNombre() + " " + p.getApellidos());
        holder.tvEdad.setText("Edad: " + p.getEdad());
        holder.tvSexo.setText("Sexo: " + p.getSexo());
        holder.tvContacto.setText("Contacto: " + p.getContacto());
        holder.tvPadecimiento.setText("Padecimiento: " + p.getPadecimiento());
        holder.tvFolio.setText("Folio: " + p.getFolio());
        holder.tvFechaRegistro.setText("Fecha: " + p.getFechaRegistro());

        holder.btnAtender.setOnClickListener(view -> {
            Context context = view.getContext();
            Intent intent = new Intent(context, AtenderPacienteActivity.class);
            intent.putExtra("nombre", p.getNombre());
            intent.putExtra("apellidos", p.getApellidos());
            intent.putExtra("edad", p.getEdad());
            intent.putExtra("sexo", p.getSexo());
            intent.putExtra("contacto", p.getContacto());
            intent.putExtra("padecimiento", p.getPadecimiento());
            intent.putExtra("folio", p.getFolio());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return listaPacientes.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvEdad, tvSexo, tvContacto, tvPadecimiento, tvFolio, tvFechaRegistro;
        Button btnAtender;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvEdad = itemView.findViewById(R.id.tvEdad);
            tvSexo = itemView.findViewById(R.id.tvSexo);
            tvContacto = itemView.findViewById(R.id.tvContacto);
            tvPadecimiento = itemView.findViewById(R.id.tvPadecimiento);
            tvFolio = itemView.findViewById(R.id.tvFolio);
            tvFechaRegistro = itemView.findViewById(R.id.tvFechaRegistro); // Nuevo
            btnAtender = itemView.findViewById(R.id.btnAtender);
        }
    }
}
