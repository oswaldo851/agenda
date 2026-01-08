package com.example.agenda;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class Agenda extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agenda);
    }
    public void Lunes(View view){
        Intent lun = new Intent(this, Notas.class);
        startActivity(lun);
    }
    public void Martes(View view){
        Intent mar = new Intent(this, Notas.class);
        startActivity(mar);
    }
    public void Miercoles(View view){
        Intent mierc = new Intent(this, Notas.class);
        startActivity(mierc);
    }
    public void Jueves(View view){
        Intent juev = new Intent(this, Notas.class);
        startActivity(juev);
    }
    public void Viernes(View view){
        Intent viern = new Intent(this, Notas.class);
        startActivity(viern);
    }
    public void Sabado(View view){
        Intent sab = new Intent(this, Notas.class);
        startActivity(sab);
    }
    public void Domingo(View view){
        Intent dom = new Intent(this, Notas.class);
        startActivity(dom);
    }

    public void Salir4(View view){
        Intent sal4 = new Intent(this, Iniciar_sesion.class);
        startActivity(sal4);
    }
}
