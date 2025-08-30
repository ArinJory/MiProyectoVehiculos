package com.senati.vehiculosapp;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

// Adapter para conectar la lista de Vehiculos con el RecyclerView
public class VehiculoAdapter extends RecyclerView.Adapter<VehiculoAdapter.VehiculoViewHolder> {

    private Context context;
    private List<Vehiculo> listaVehiculos;

    // Constructor
    public VehiculoAdapter(List<Vehiculo> listaVehiculos) {
        this.context = context;
        this.listaVehiculos = listaVehiculos;
    }

    @NonNull
    @Override
    public VehiculoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflar la vista del item_vehiculo
        View view = LayoutInflater.from(context).inflate(R.layout.item_vehiculo, parent, false);
        return new VehiculoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VehiculoViewHolder holder, int position) {
        Vehiculo vehiculo = listaVehiculos.get(position);

        // Asignar valores a los TextView
        holder.tvMarca.setText("Marca: " + vehiculo.getMarca());
        holder.tvModelo.setText("Modelo: " + vehiculo.getModelo());
        holder.tvColor.setText("Color: " + vehiculo.getColor());
        holder.tvPlaca.setText("Placa: " + vehiculo.getPlaca());
        holder.tvPrecio.setText("Precio: $" + vehiculo.getPrecio());
    }

    @Override
    public int getItemCount() {
        return listaVehiculos.size();
    }

    // ViewHolder que referencia los TextView del item_vehiculo.xml
    public static class VehiculoViewHolder extends RecyclerView.ViewHolder {

        TextView tvMarca, tvModelo, tvColor, tvPlaca, tvPrecio;

        public VehiculoViewHolder(@NonNull View itemView) {
            super(itemView);

            tvMarca = itemView.findViewById(R.id.tvMarca);
            tvModelo = itemView.findViewById(R.id.tvModelo);
            tvColor = itemView.findViewById(R.id.tvColor);
            tvPlaca = itemView.findViewById(R.id.tvPlaca);
            tvPrecio = itemView.findViewById(R.id.tvPrecio);
        }
    }
}
