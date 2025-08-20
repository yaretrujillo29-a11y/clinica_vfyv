package com.example.clinica;

import android.app.AlertDialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.*;
import android.widget.*;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class CitasAdapter extends RecyclerView.Adapter<CitasAdapter.CitaViewHolder> {

    public interface OnCitaClickListener {
        void onCitaClick(Citas cita);
    }

    private Context context;
    private List<Citas> listaCitas;
    private OnCitaClickListener listener;

    public CitasAdapter(Context context, List<Citas> listaCitas, OnCitaClickListener listener) {
        this.context = context;
        this.listaCitas = listaCitas;
        this.listener = listener;
    }

    @Override
    public CitaViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_cita, parent, false);
        return new CitaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(CitaViewHolder holder, int position) {
        Citas cita = listaCitas.get(position);

        holder.tvNombre.setText(cita.getNombre() + " " + cita.getApellidos());
        holder.tvFolio.setText("Folio: " + cita.getFolio());
        holder.tvHorario.setText("Horario: " + cita.getHorario());
        holder.tvObservacion.setText("Observación: " + cita.getObservacion());
        holder.tvFecha.setText("Fecha registro: " + cita.getFechaRegistro());
        holder.tvEstado.setText(cita.getEstado_actual());

        // Colores según estado
        switch (cita.getEstado_actual()) {
            case "Mejorando":
                holder.viewEstado.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFA500")));
                break;
            case "Estable":
                holder.viewEstado.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#00FF00")));
                break;
            case "Grave":
                holder.viewEstado.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FF0000")));
                break;
            case "Recuperado":
                holder.viewEstado.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#0000FF")));
                break;
            case "Sin Revisar":
            default:
                holder.viewEstado.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#888888")));
                break;
        }

        // Click del botón Editar
        holder.btnEditar.setOnClickListener(v -> {
            if(listener != null){
                listener.onCitaClick(cita);
            }
        });

        // Botón Eliminar
        holder.btnEliminar.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Eliminar Cita")
                    .setMessage("¿Seguro que deseas eliminar esta cita?")
                    .setPositiveButton("Sí", (dialog, which) -> eliminarCita(cita.getId(), position))
                    .setNegativeButton("No", null)
                    .show();
        });
    }

    private void eliminarCita(String id, int position) {
        String url = constantes.URL_ELIMINAR_CITA;

        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> {
                    listaCitas.remove(position);
                    notifyItemRemoved(position);
                    Toast.makeText(context, "Cita eliminada", Toast.LENGTH_SHORT).show();
                },
                error -> Toast.makeText(context, "Error al eliminar", Toast.LENGTH_SHORT).show()
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String,String> params = new HashMap<>();
                params.put("id", id);
                return params;
            }
        };

        Volley.newRequestQueue(context).add(request);
    }

    @Override
    public int getItemCount() {
        return listaCitas.size();
    }

    public static class CitaViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvFolio, tvHorario, tvObservacion, tvFecha, tvEstado;
        View viewEstado;
        Button btnEditar, btnEliminar;

        public CitaViewHolder(View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreCita);
            tvFolio = itemView.findViewById(R.id.tvFolioCita);
            tvHorario = itemView.findViewById(R.id.tvHorarioCita);
            tvObservacion = itemView.findViewById(R.id.tvObservacionCita);
            tvFecha = itemView.findViewById(R.id.tvFechaCita);
            tvEstado = itemView.findViewById(R.id.tvEstadoCita);
            viewEstado = itemView.findViewById(R.id.viewEstado);
            btnEditar = itemView.findViewById(R.id.btnEditarCita);
            btnEliminar = itemView.findViewById(R.id.btnEliminarCita);
        }
    }
}
