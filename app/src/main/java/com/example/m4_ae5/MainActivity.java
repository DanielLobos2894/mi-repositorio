package com.example.m4_ae5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etUrl;
    private CheckBox cbConfirm;
    private Button btnGo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUrl = findViewById(R.id.etUrl);
        cbConfirm = findViewById(R.id.cbConfirm);
        btnGo = findViewById(R.id.btnGo);

        btnGo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = etUrl.getText().toString();
                boolean isChecked = cbConfirm.isChecked();

                // Mensaje Toast como pide el desafío
                String status = isChecked ? "Marcada" : "Desmarcada";
                Toast.makeText(MainActivity.this,
                        "Casilla: " + status + " - Texto: " + url,
                        Toast.LENGTH_LONG).show();

                if (!url.isEmpty()) {
                    // Pasar a la segunda ventana por medio de Intent
                    Intent intent = new Intent(MainActivity.this, WebActivity.class);
                    intent.putExtra("URL_DATA", url);
                    startActivity(intent);
                } else {
                    etUrl.setError("Debe ingresar una dirección");
                }
            }
        });
    }
}