package com.example.huellitasapps;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private Button btnAgregar;
    private RecyclerView recyclerMascotas;

    private FirebaseFirestore db;

    private List<Mascota> listaMascotas;
    private MascotaAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAgregar = findViewById(R.id.btnAgregar);
        recyclerMascotas = findViewById(R.id.recyclerMascotas);

        db = FirebaseFirestore.getInstance();

        listaMascotas = new ArrayList<>();

        adapter = new MascotaAdapter(
                listaMascotas,
                mascota -> {

                    Intent intent = new Intent(
                            MainActivity.this,
                            VerActivity.class);

                    intent.putExtra("id", mascota.getId());

                    startActivity(intent);
                });

        recyclerMascotas.setLayoutManager(
                new LinearLayoutManager(this));

        recyclerMascotas.setAdapter(adapter);

        btnAgregar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    AgregarActivity.class);

            startActivity(intent);

        });

        cargarMascotas();
    }

    private void cargarMascotas() {

        db.collection("mascotas")
                .addSnapshotListener((value, error) -> {

                    if (error != null) {
                        return;
                    }

                    if (value == null) {
                        return;
                    }

                    listaMascotas.clear();

                    for (DocumentSnapshot doc : value.getDocuments()) {

                        Mascota mascota =
                                doc.toObject(Mascota.class);

                        if (mascota != null) {

                            mascota.setId(doc.getId());

                            listaMascotas.add(mascota);
                        }
                    }

                    adapter.notifyDataSetChanged();
                });
    }
}
