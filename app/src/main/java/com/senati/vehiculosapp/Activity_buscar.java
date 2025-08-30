package com.senati.vehiculosapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class Activity_buscar extends AppCompatActivity {

    private RecyclerView rvVehiculos;
    private VehiculoAdapter vehiculoAdapter;
    private List<Vehiculo> listaVehiculos;
    private List<Vehiculo> listaFiltrada;

    private EditText etBuscar; // Campo de búsqueda

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buscar);

        rvVehiculos = findViewById(R.id.rvVehiculos);
        rvVehiculos.setLayoutManager(new LinearLayoutManager(this));

        etBuscar = new EditText(this);
        etBuscar.setHint("Buscar por modelo o marca");
        ((LinearLayout) rvVehiculos.getParent()).addView(etBuscar, 1);

        // Lista de ejemplo (luego puedes llenarla con base de datos)
        listaVehiculos = new ArrayList<>();
        listaVehiculos.add(new Vehiculo("Toyota", "Corolla", "Rojo", 12000.0, "ABC-123"));
        listaVehiculos.add(new Vehiculo("Honda", "Civic", "Negro", 15000.0, "XYZ-987"));
        listaVehiculos.add(new Vehiculo("Nissan", "Sentra", "Blanco", 11000.0, "LMN-456"));

        listaFiltrada = new ArrayList<>(listaVehiculos);

        vehiculoAdapter = new VehiculoAdapter(listaFiltrada);
        rvVehiculos.setAdapter(vehiculoAdapter);

        // Filtro de búsqueda
        etBuscar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filtrar(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });
    }

    private void filtrar(String texto) {
        listaFiltrada.clear();
        for (Vehiculo v : listaVehiculos) {
            if (v.getMarca().toLowerCase().contains(texto.toLowerCase()) ||
                    v.getModelo().toLowerCase().contains(texto.toLowerCase())) {
                listaFiltrada.add(v);
            }
        }
        vehiculoAdapter.notifyDataSetChanged();
    }
}
