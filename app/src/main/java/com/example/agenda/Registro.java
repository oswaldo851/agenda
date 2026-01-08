package com.example.agenda;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class Registro extends AppCompatActivity {

    private EditText etNombre;
    private EditText etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        etNombre = (EditText)findViewById(R.id.etNombre);
        etPassword = (EditText)findViewById(R.id.etPassword);

    }
    public void Registrar(View view){
        String nombre = etNombre.getText().toString();
        String password = etPassword.getText().toString();

        if (nombre.length()==0) {
            Toast.makeText(this, "Ingresa tu nombre", Toast.LENGTH_SHORT).show();


        }
        else if (password.length()==0){
            Toast.makeText(this, "Ingresa una contraseña", Toast.LENGTH_SHORT).show();

        }

        else if (nombre.length()!=0 && password.length()!=0){
            Toast.makeText(this, "Bienvenido a tu Agenda", Toast.LENGTH_SHORT).show();
            Intent inicio = new Intent(this, Agenda.class);
            startActivity(inicio);
        }
        }



    public void Salir2(View view){
     Intent sali2 = new Intent(this, MainActivity.class);
     startActivity(sali2);
    }

   public void Irinicio(View view){
       Intent inicio = new Intent(this, Iniciar_sesion.class);
       startActivity(inicio);
   }
}
