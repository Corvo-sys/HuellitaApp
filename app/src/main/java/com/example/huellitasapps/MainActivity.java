package com.example.huellitasapps;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnAgregar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAgregar = findViewById(R.id.btnAgregar);

        btnAgregar.setOnClickListener(v -> {

            Intent intent =
                    new Intent(MainActivity.this,
                            AgregarActivity.class);

            startActivity(intent);

        });
    }
}