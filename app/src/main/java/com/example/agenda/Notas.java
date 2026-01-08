package com.example.agenda;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class Notas extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notas);
    }
    public void Regresar(View view){
        Intent reg = new Intent(this, Agenda.class);
        startActivity(reg);
    }
    public void Siguiente(View view){
        Intent sig = new Intent(this, Atajos.class);
        startActivity(sig);
    }
}
