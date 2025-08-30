package com.senati.vehiculosapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Activity_editar extends AppCompatActivity {

    private EditText etMarca, etModelo, etColor, etPrecio, etPlaca;
    private Button btnActualizar;

    private Vehiculo vehiculo; // objeto a editar
    private int position;      // posición del objeto en la lista

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar);

        etMarca = findViewById(R.id.etMarcaEditar);
        etModelo = findViewById(R.id.etModeloEditar);
        etColor = findViewById(R.id.etColorEditar);
        etPrecio = findViewById(R.id.etPrecioEditar);
        etPlaca = findViewById(R.id.etPlacaEditar);
        btnActualizar = findViewById(R.id.btnActualizar);

        // Recibir datos del intent
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("vehiculo")) {
            vehiculo = (Vehiculo) intent.getSerializableExtra("vehiculo");
            position = intent.getIntExtra("position", -1);

            if (vehiculo != null) {
                etMarca.setText(vehiculo.getMarca());
                etModelo.setText(vehiculo.getModelo());
                etColor.setText(vehiculo.getColor());
                etPrecio.setText(String.valueOf(vehiculo.getPrecio()));
                etPlaca.setText(vehiculo.getPlaca());
            }
        }

        // Acción del botón Actualizar
        btnActualizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (vehiculo != null) {

                    vehiculo.setMarca(etMarca.getText().toString());
                    vehiculo.setModelo(etModelo.getText().toString());
                    vehiculo.setColor(etColor.getText().toString());

                    try {
                        vehiculo.setPrecio(Double.parseDouble(etPrecio.getText().toString()));
                    } catch (NumberFormatException e) {
                        vehiculo.setPrecio(0.0);
                    }

                    vehiculo.setPlaca(etPlaca.getText().toString());

                    // Enviar el objeto actualizado de vuelta
                    Intent resultIntent = new Intent();
                    resultIntent.putExtra("vehiculo", vehiculo);
                    resultIntent.putExtra("position", position);
                    setResult(RESULT_OK, resultIntent);
                    finish();

                    Toast.makeText(Activity_editar.this, "Vehículo actualizado", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
