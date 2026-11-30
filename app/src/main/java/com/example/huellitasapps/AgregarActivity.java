package com.example.huellitasapps;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

public class AgregarActivity extends AppCompatActivity {

    private EditText etNombre;
    private EditText etEspecie;
    private EditText etEdad;
    private EditText etEstado;
    private EditText etDescripcion;

    private CheckBox cbVacunado;

    private Button btnGuardar;

    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agregar);

        etNombre = findViewById(R.id.etNombre);
        etEspecie = findViewById(R.id.etEspecie);
        etEdad = findViewById(R.id.etEdad);
        etEstado = findViewById(R.id.etEstado);
        etDescripcion = findViewById(R.id.etDescripcion);

        cbVacunado = findViewById(R.id.cbVacunado);
        btnGuardar = findViewById(R.id.btnGuardar);

        db = FirebaseFirestore.getInstance();

        btnGuardar.setOnClickListener(view -> guardarMascota());
    }

    private void guardarMascota() {

        String nombre = etNombre.getText().toString().trim();
        String especie = etEspecie.getText().toString().trim();
        String edadTexto = etEdad.getText().toString().trim();
        String estado = etEstado.getText().toString().trim();
        String descripcion = etDescripcion.getText().toString().trim();

        if(nombre.isEmpty() ||
                especie.isEmpty() ||
                edadTexto.isEmpty() ||
                estado.isEmpty()) {

            Toast.makeText(this,
                    "Complete los campos",
                    Toast.LENGTH_SHORT).show();

            return;
        }

        int edad = Integer.parseInt(edadTexto);

        boolean vacunado = cbVacunado.isChecked();

        Mascota mascota = new Mascota(
                nombre,
                especie,
                edad,
                vacunado,
                estado,
                descripcion
        );

        db.collection("mascotas")
                .add(mascota)
                .addOnSuccessListener(documentReference -> {

                    Toast.makeText(this,
                            "Mascota guardada",
                            Toast.LENGTH_SHORT).show();

                    finish();

                })
                .addOnFailureListener(e -> {

                    Toast.makeText(this,
                            "Error al guardar",
                            Toast.LENGTH_SHORT).show();

                });
    }
}