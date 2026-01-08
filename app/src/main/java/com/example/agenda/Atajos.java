package com.example.agenda;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class Atajos extends AppCompatActivity {

    private Button btnCamara;
    private Button btnContactos;
    private Button btnConfiguracion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_atajos);

        btnCamara = (Button) findViewById(R.id.btnCamara);
        btnContactos = (Button) findViewById(R.id.btnContactos);
        btnConfiguracion = (Button) findViewById(R.id.btnConfiguraciones_app);


        btnCamara.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent cam = new Intent(Atajos.this, Camara.class);
                startActivity(cam);
            }
        });
        btnContactos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
              String telefono = btnContactos.getText().toString();
              Intent contacto = new Intent(Intent.ACTION_DIAL);
                Uri.fromParts("tel","+52"+telefono, null);
                startActivity(contacto);
            }
        });
        btnConfiguracion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent config = new Intent(Atajos.this, Configuraciones_app.class);
                startActivity(config);
            }
        });

    }
    public void Facebook(View view){
        Intent face = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com/"));
        startActivity(face);
    }
    public void Twitter(View view){
        Intent twitt = new Intent(Intent.ACTION_VIEW, Uri.parse("https://twitter.com/?lang=en"));
        startActivity(twitt);
    }
    public void Google(View view){
        Intent goog = new Intent(Intent.ACTION_VIEW, Uri.parse("https://google.com/"));
        startActivity(goog);
    }

    public void Regresar2(View view){
        Intent reg2 = new Intent(this, Agenda.class);
        startActivity(reg2);
    }
    public void Siguiente2(View view){
        Intent sig2 = new Intent(this, Archivo_Notas.class);
        startActivity(sig2);
    }
}
