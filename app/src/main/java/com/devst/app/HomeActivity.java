package com.devst.app;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    private String emailUsuario; // Variable para guardar el email recibido
    private TextView tvBienvenida; // TextView para mostrar el mensaje de bienvenida

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        // CONECTAR el TextView de bienvenida
        tvBienvenida = findViewById(R.id.tvBienvenida);

        // RECIBIR el email desde LoginActivity
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("email_usuario")) {
            emailUsuario = intent.getStringExtra("email_usuario");

            // ACTUALIZAR el texto del TextView con el email
            tvBienvenida.setText("Bienvenido: " + emailUsuario);
        } else {
            // Si no hay email, mostrar mensaje genérico
            tvBienvenida.setText("Bienvenido");
        }

        // CONECTAR los botones del layout
        Button btnIrPerfil = findViewById(R.id.btnIrPerfil);
        Button btnAbrirWeb = findViewById(R.id.btnAbrirWeb);
        Button btnEnviarCorreo = findViewById(R.id.btnEnviarCorreo);
        Button btnCompartir = findViewById(R.id.btnCompartir);

        // CONFIGURAR botón "Ir a Perfil" con Intent EXPLÍCITO
        btnIrPerfil.setOnClickListener(v -> {
            // Intent explícito: le decimos exactamente a qué Activity ir
            Intent intentPerfil = new Intent(HomeActivity.this, PerfilActivity.class);

            // Le pasamos el email usando putExtra
            intentPerfil.putExtra("email_usuario", emailUsuario);

            // Iniciamos la Activity
            startActivity(intentPerfil);
        });

        // CONFIGURAR botón "Abrir Web" con Intent IMPLÍCITO
        btnAbrirWeb.setOnClickListener(v -> {
            Intent intentWeb = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.santotomas.cl"));
            startActivity(intentWeb);
        });
        // CONFIGURAR botón "Enviar Correo" con Intent IMPLÍCITO
        btnEnviarCorreo.setOnClickListener(v -> {
            // Intent implícito para enviar email
            Intent intentEmail = new Intent(Intent.ACTION_SENDTO);
            intentEmail.setData(Uri.parse("mailto:")); // Solo apps de email por ahora jeje
            intentEmail.putExtra(Intent.EXTRA_EMAIL, new String[]{"contacto@santotomas.cl"});
            intentEmail.putExtra(Intent.EXTRA_SUBJECT, "Consulta desde la App");
            intentEmail.putExtra(Intent.EXTRA_TEXT, "Hola, tengo una consulta...");

            // Intentamos abrir la app de correo
            try {
                startActivity(Intent.createChooser(intentEmail, "Enviar correo con:"));
            } catch (android.content.ActivityNotFoundException ex) {
                Toast.makeText(this, "No hay app de correo instalada", Toast.LENGTH_SHORT).show();
            }
        });

        // CONFIGURAR botón "Compartir" con Intent IMPLÍCITO
        btnCompartir.setOnClickListener(v -> {
            // Intent implícito para compartir texto
            Intent intentCompartir = new Intent(Intent.ACTION_SEND);
            intentCompartir.setType("text/plain");
            intentCompartir.putExtra(Intent.EXTRA_TEXT,
                    "¡Hola mi nombre es Tiffany, mira esta increíble app! Descárgala desde la Play Store.");

            // Mostramos el selector de apps para compartir
            startActivity(Intent.createChooser(intentCompartir, "Compartir mediante:"));
        });
    }
}