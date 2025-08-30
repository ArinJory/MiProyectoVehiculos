package com.senati.vehiculosapp;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class Activity_listar extends AppCompatActivity {

    RecyclerView rvVehiculos;
    VehiculoAdapter vehiculoAdapter;
    List<Vehiculo> listaVehiculos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listar);

        rvVehiculos = findViewById(R.id.rvVehiculos);
        rvVehiculos.setLayoutManager(new LinearLayoutManager(this));

        // Inicializamos la lista
        listaVehiculos = new ArrayList<>();
        cargarDatosPrueba(); // 👈 Solo para probar

        // Configuramos el adapter
        vehiculoAdapter = new VehiculoAdapter(listaVehiculos);
        rvVehiculos.setAdapter(vehiculoAdapter);
    }

    // Método para agregar algunos vehículos de prueba
    private void cargarDatosPrueba() {
        listaVehiculos.add(new Vehiculo("Toyota", "Corolla", "Rojo", "15000", "ABC-123"));
        listaVehiculos.add(new Vehiculo("Nissan", "Versa", "Negro", "12000", "XYZ-456"));
        listaVehiculos.add(new Vehiculo("Honda", "Civic", "Blanco", "18000", "LMN-789"));
    }
}