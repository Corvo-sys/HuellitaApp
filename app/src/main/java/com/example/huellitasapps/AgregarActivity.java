package com.example.huellitasapps;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

public class AgregarActivity extends AppCompatActivity {

    private EditText etNombre;
    private EditText etEspecie;
    private EditText etEdad;
    private Spinner spEstado;
    private EditText etDescripcion;
    private CheckBox cbVacunado;
    private Button btnGuardar;
    private Button btnRegresar;

    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agregar);

        etNombre = findViewById(R.id.etNombre);
        etEspecie = findViewById(R.id.etEspecie);
        etEdad = findViewById(R.id.etEdad);
        spEstado = findViewById(R.id.spEstado);
        ArrayAdapter<CharSequence> adapter = new ArrayAdapter<CharSequence>(this, android.R.layout.simple_spinner_item, getResources().getStringArray(R.array.estados_mascota)) {

            @Override
            public View getView(int position, View convertView, android.view.ViewGroup parent) {

                TextView textView = (TextView) super.getView(position, convertView, parent);

                String estado = getItem(position).toString();

                if (estado.equals("Disponible")) {
                    textView.setTextColor(Color.parseColor("#4CAF50"));

                } else if (estado.equals("En adopción")) {
                    textView.setTextColor(Color.parseColor("#2196F3"));

                } else if (estado.equals("Adoptado")) {
                    textView.setTextColor(Color.parseColor("#9C27B0"));

                } else if (estado.equals("En tratamiento")) {
                    textView.setTextColor(Color.parseColor("#FF9800"));
                }

                return textView;
            }

            @Override
            public View getDropDownView(int position, View convertView, android.view.ViewGroup parent) {

                TextView textView = (TextView) super.getDropDownView(position, convertView, parent);

                String estado = getItem(position).toString();

                if (estado.equals("Disponible")) {
                    textView.setTextColor(Color.parseColor("#4CAF50"));

                } else if (estado.equals("En adopción")) {
                    textView.setTextColor(Color.parseColor("#2196F3"));

                } else if (estado.equals("Adoptado")) {
                    textView.setTextColor(Color.parseColor("#9C27B0"));

                } else if (estado.equals("En tratamiento")) {
                    textView.setTextColor(Color.parseColor("#FF9800"));
                }

                return textView;
            }
        };

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spEstado.setAdapter(adapter);
        etDescripcion = findViewById(R.id.etDescripcion);

        cbVacunado = findViewById(R.id.cbVacunado);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnGuardar.setBackgroundTintList(null);
        btnRegresar = findViewById(R.id.btnRegresar);
        btnRegresar.setBackgroundTintList(null);

        db = FirebaseFirestore.getInstance();

        btnGuardar.setOnClickListener(view -> guardarMascota());
        btnRegresar.setOnClickListener(view -> finish());
    }

    private void guardarMascota() {

        String nombre = etNombre.getText().toString().trim();
        String especie = etEspecie.getText().toString().trim();
        String edadTexto = etEdad.getText().toString().trim();
        String estado = spEstado.getSelectedItem().toString().trim();
        String descripcion = etDescripcion.getText().toString().trim();

        if (nombre.isEmpty() || especie.isEmpty() || edadTexto.isEmpty() || estado.isEmpty()) {

            Toast.makeText(this, "Complete los campos", Toast.LENGTH_SHORT).show();

            return;
        }

        int edad = Integer.parseInt(edadTexto);

        boolean vacunado = cbVacunado.isChecked();

        Mascota mascota = new Mascota(nombre, especie, edad, vacunado, estado, descripcion);

        db.collection("mascotas").add(mascota).addOnSuccessListener(documentReference -> {

            Toast.makeText(this, "Mascota guardada", Toast.LENGTH_SHORT).show();

            finish();
        }).addOnFailureListener(e -> {Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show();});
    }
}