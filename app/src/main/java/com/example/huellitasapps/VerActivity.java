package com.example.huellitasapps;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.firestore.FirebaseFirestore;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

public class VerActivity extends AppCompatActivity {

    private TextView txtNombre;
    private TextView txtEspecie;
    private TextView txtEdad;
    private TextView txtVacunado;
    private TextView txtEstado;
    private TextView txtDescripcion;

    private Button btnEditar;
    private Button btnEliminar;

    private FirebaseFirestore db;

    private String idDocumento;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver);

        txtNombre = findViewById(R.id.txtNombre);
        txtEspecie = findViewById(R.id.txtEspecie);
        txtEdad = findViewById(R.id.txtEdad);
        txtVacunado = findViewById(R.id.txtVacunado);
        txtEstado = findViewById(R.id.txtEstado);
        txtDescripcion = findViewById(R.id.txtDescripcion);

        btnEditar = findViewById(R.id.btnEditar);
        btnEliminar = findViewById(R.id.btnEliminar);

        db = FirebaseFirestore.getInstance();

        idDocumento = getIntent().getStringExtra("id");

        btnEditar.setOnClickListener(v -> {

            Intent intent = new Intent(VerActivity.this, EditarActivity.class);
            intent.putExtra("id", idDocumento);
            startActivity(intent);

        });

        btnEliminar.setOnClickListener(v -> {new AlertDialog.Builder(VerActivity.this).setTitle("Eliminar Mascota").setMessage("¿Está seguro que desea eliminar esta mascota?").setPositiveButton("Sí", (dialog, which) -> {
            eliminarMascota();}).setNegativeButton("No", null).show();
        });

        cargarMascota();
    }

    private void cargarMascota() {

        db.collection("mascotas")
                .document(idDocumento)
                .get()
                .addOnSuccessListener(documentSnapshot -> {

                    Mascota mascota =
                            documentSnapshot.toObject(Mascota.class);

                    if (mascota != null) {

                        txtNombre.setText(mascota.getNombre());

                        txtEspecie.setText("Especie: " + mascota.getEspecie());

                        txtEdad.setText("Edad: " + mascota.getEdad());

                        txtVacunado.setText("Vacunado: " + (mascota.isVacunado() ? "Sí" : "No"));

                        txtEstado.setText("Estado: " + mascota.getEstado());

                        txtDescripcion.setText("Descripción: " + mascota.getDescripcion());
                    }
                });
    }

    private void eliminarMascota() {

        db.collection("mascotas").document(idDocumento).delete().addOnSuccessListener(unused -> {
            Toast.makeText(this, "Mascota eliminada", Toast.LENGTH_SHORT).show();
            finish();
        }).addOnFailureListener(e -> {Toast.makeText(this, "Error al eliminar", Toast.LENGTH_SHORT).show();});
    }
}