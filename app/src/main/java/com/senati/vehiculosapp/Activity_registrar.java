package com.senati.vehiculosapp;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class Activity_registrar extends AppCompatActivity {

    EditText etMarca, etModelo, etColor, etPrecio, etPlaca;
    Button btnGuardar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registrar);

        // Referencias
        etMarca = findViewById(R.id.etMarca);
        etModelo = findViewById(R.id.etModelo);
        etColor = findViewById(R.id.etColor);
        etPrecio = findViewById(R.id.etPrecio);
        etPlaca = findViewById(R.id.etPlaca);
        btnGuardar = findViewById(R.id.btnGuardar);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarVehiculo();
            }
        });
    }

    private void guardarVehiculo() {
        String marca = etMarca.getText().toString().trim();
        String modelo = etModelo.getText().toString().trim();
        String color = etColor.getText().toString().trim();
        String precio = etPrecio.getText().toString().trim();
        String placa = etPlaca.getText().toString().trim();

        if (marca.isEmpty() || modelo.isEmpty() || color.isEmpty() || precio.isEmpty() || placa.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        String mensaje = "Vehículo registrado:\n" +
                "Marca: " + marca + "\n" +
                "Modelo: " + modelo + "\n" +
                "Color: " + color + "\n" +
                "Precio: " + precio + "\n" +
                "Placa: " + placa;

        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();

        // Limpia los campos
        etMarca.setText("");
        etModelo.setText("");
        etColor.setText("");
        etPrecio.setText("");
        etPlaca.setText("");
    }
}
