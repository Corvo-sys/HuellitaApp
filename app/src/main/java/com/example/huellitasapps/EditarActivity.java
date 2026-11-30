package com.example.huellitasapps;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class EditarActivity extends AppCompatActivity {

    private EditText etNombre;
    private EditText etEspecie;
    private EditText etEdad;
    private EditText etEstado;
    private EditText etDescripcion;

    private CheckBox cbVacunado;

    private Button btnActualizar;

    private FirebaseFirestore db;

    private String idDocumento;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar);

        etNombre = findViewById(R.id.etNombre);
        etEspecie = findViewById(R.id.etEspecie);
        etEdad = findViewById(R.id.etEdad);
        etEstado = findViewById(R.id.etEstado);
        etDescripcion = findViewById(R.id.etDescripcion);

        cbVacunado = findViewById(R.id.cbVacunado);

        btnActualizar = findViewById(R.id.btnActualizar);

        db = FirebaseFirestore.getInstance();

        idDocumento = getIntent().getStringExtra("id");

        cargarMascota();


        btnActualizar.setOnClickListener(v -> actualizarMascota());
    }

    private void cargarMascota() {

        db.collection("mascotas").document(idDocumento).get().addOnSuccessListener(documentSnapshot -> {Mascota mascota = documentSnapshot.toObject(Mascota.class);

            if (mascota != null) {

                etNombre.setText(mascota.getNombre());
                etEspecie.setText(mascota.getEspecie());

                etEdad.setText(String.valueOf(mascota.getEdad()));

                cbVacunado.setChecked(mascota.isVacunado());

                etEstado.setText(mascota.getEstado());

                etDescripcion.setText(mascota.getDescripcion());
            }
        });
    }

    private void actualizarMascota() {

        Map<String, Object> datos = new HashMap<>();

        datos.put("nombre", etNombre.getText().toString().trim());

        datos.put("especie", etEspecie.getText().toString().trim());

        datos.put("edad", Integer.parseInt(etEdad.getText().toString().trim()));

        datos.put("vacunado", cbVacunado.isChecked());

        datos.put("estado", etEstado.getText().toString().trim());

        datos.put("descripcion", etDescripcion.getText().toString().trim());

        db.collection("mascotas").document(idDocumento).update(datos).addOnSuccessListener(unused -> {
            Toast.makeText(this, "Mascota actualizada", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(EditarActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();

        }).addOnFailureListener(e -> {Toast.makeText(this, "Error al actualizar", Toast.LENGTH_SHORT).show();});
    }
}