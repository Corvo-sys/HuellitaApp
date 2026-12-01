package com.example.huellitasapps;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class EditarActivity extends AppCompatActivity {

    private EditText etNombre;
    private EditText etEspecie;
    private EditText etEdad;
    private Spinner spEstado;
    private EditText etDescripcion;
    private CheckBox cbVacunado;
    private Button btnActualizar;
    private Button btnRegresar;
    private FirebaseFirestore db;
    private String idDocumento;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar);

        etNombre = findViewById(R.id.etNombre);
        etEspecie = findViewById(R.id.etEspecie);
        etEdad = findViewById(R.id.etEdad);
        spEstado = findViewById(R.id.spEstado);
        etDescripcion = findViewById(R.id.etDescripcion);

        cbVacunado = findViewById(R.id.cbVacunado);

        btnActualizar = findViewById(R.id.btnActualizar);
        btnActualizar.setBackgroundTintList(null);

        db = FirebaseFirestore.getInstance();

        ArrayAdapter<CharSequence> adapter = new ArrayAdapter<CharSequence>(this, android.R.layout.simple_spinner_item, getResources().getStringArray(R.array.estados_mascota)) {

            private void aplicarColor(TextView textView, String estado) {

                if (estado.equals("Disponible")) {
                    textView.setTextColor(Color.parseColor("#4CAF50"));
                } else if (estado.equals("En adopción")) {
                    textView.setTextColor(Color.parseColor("#2196F3"));
                } else if (estado.equals("Adoptado")) {
                    textView.setTextColor(Color.parseColor("#9C27B0"));
                } else if (estado.equals("En tratamiento")) {
                    textView.setTextColor(Color.parseColor("#FF9800"));
                }
            }

            @Override
            public View getView(int position, View convertView, ViewGroup parent) {

                TextView textView = (TextView) super.getView(position, convertView, parent);
                aplicarColor(textView, getItem(position).toString());

                return textView;
            }

            @Override
            public View getDropDownView(int position, View convertView, ViewGroup parent) {
                TextView textView = (TextView) super.getDropDownView(position, convertView, parent);
                aplicarColor(textView, getItem(position).toString());

                return textView;
            }
        };

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spEstado.setAdapter(adapter);

        idDocumento = getIntent().getStringExtra("id");
        btnRegresar = findViewById(R.id.btnRegresar);
        btnRegresar.setBackgroundTintList(null);

        cargarMascota();

        btnActualizar.setOnClickListener(v -> actualizarMascota());
        btnRegresar.setOnClickListener(view -> finish());
    }

    private void cargarMascota() {db.collection("mascotas").document(idDocumento).get().addOnSuccessListener(documentSnapshot -> {

            Mascota mascota = documentSnapshot.toObject(Mascota.class);

            if (mascota != null) {

                etNombre.setText(mascota.getNombre());
                etEspecie.setText(mascota.getEspecie());

                etEdad.setText(String.valueOf(mascota.getEdad()));

                cbVacunado.setChecked(mascota.isVacunado());

                String estadoActual = mascota.getEstado();

                for (int i = 0; i < spEstado.getCount(); i++) {

                    if (spEstado.getItemAtPosition(i).toString().equals(estadoActual)) {
                        spEstado.setSelection(i);
                        break;
                    }
                }etDescripcion.setText(mascota.getDescripcion());
            }}).addOnFailureListener(e -> Toast.makeText(this, "Error al cargar mascota", Toast.LENGTH_SHORT).show());
    }

    private void actualizarMascota() {

        Map<String, Object> datos = new HashMap<>();

        String edadTexto = etEdad.getText().toString().trim();

        if (etNombre.getText().toString().trim().isEmpty() || etEspecie.getText().toString().trim().isEmpty() || edadTexto.isEmpty()) {

            Toast.makeText(this, "Complete los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        int edad;

        try {
            edad = Integer.parseInt(edadTexto);

            if (edad < 0) {Toast.makeText(this, "La edad no puede ser negativa", Toast.LENGTH_SHORT).show();
                return;
            }

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Ingrese una edad válida", Toast.LENGTH_SHORT).show();
            return;
        }

        datos.put("nombre", etNombre.getText().toString().trim());

        datos.put("especie", etEspecie.getText().toString().trim());

        datos.put("edad", edad);

        datos.put("vacunado", cbVacunado.isChecked());

        datos.put("estado", spEstado.getSelectedItem().toString());

        datos.put("descripcion", etDescripcion.getText().toString().trim());

        db.collection("mascotas").document(idDocumento).update(datos).addOnSuccessListener(unused -> {

            Toast.makeText(this, "Mascota actualizada", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(EditarActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);

            finish();

        }).addOnFailureListener(e -> Toast.makeText(this, "Error al actualizar", Toast.LENGTH_SHORT).show());
    }

}