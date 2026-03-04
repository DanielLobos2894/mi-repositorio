package com.example.m4_ae5;

import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;

public class WebActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web);

        WebView webView = findViewById(R.id.webView);

        // Recibir la URL de la primera pantalla
        String url = getIntent().getStringExtra("URL_DATA");

        // Configuración básica para navegar dentro de la app
        webView.setWebViewClient(new WebViewClient());

        // Validar formato de URL básico
        if (!url.startsWith("http")) {
            url = "https://" + url;
        }

        webView.loadUrl(url);
    }
}