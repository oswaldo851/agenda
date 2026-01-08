package com.example.agenda;

import androidx.appcompat.app.AppCompatActivity;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;


public class MainActivity extends AppCompatActivity {

    private Button btnSalir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    }

    public void Registrarse(View view){
        Intent regist = new Intent(this, Registro.class);
        startActivity(regist);
    }
    public void Inici(View view){
        Intent iniciar = new Intent(this, Iniciar_sesion.class);
        startActivity(iniciar);
    }

   public void Salir(View view){
        Intent sali = new Intent(this, Despedida.class);
        startActivity(sali);
   }

}
