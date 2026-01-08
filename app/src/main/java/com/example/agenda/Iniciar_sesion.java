package com.example.agenda;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class Iniciar_sesion extends AppCompatActivity {

    private EditText et2Nombre;
    private EditText et2Password;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_iniciar_sesion);

        et2Nombre = (EditText)findViewById(R.id.et2Nombre);
        et2Password = (EditText)findViewById(R.id.et2Password);
    }
    public void Entrar(View view){
        String nom = et2Nombre.getText().toString();
        String paswd = et2Password.getText().toString();


        if (nom.length()==0) {
            Toast.makeText(this, "Debe ingresar un nombre de usuario", Toast.LENGTH_SHORT).show();

        }
        else if (paswd.length()==0) {
            Toast.makeText(this, "Debes ingresar una contraseña", Toast.LENGTH_SHORT).show();
        }
        else if (nom.length()!=0 && paswd.length()!=0){
            Toast.makeText(this,"Verificando datos...", Toast.LENGTH_SHORT).show();

        }
       if (nom.equals("aa") && paswd.equals("aaa")){
           Toast.makeText(this, "Bienvenido a tu Blog de Notas", Toast.LENGTH_SHORT).show();
           Intent inicio2 = new Intent(this, Agenda.class);
           startActivity(inicio2);
       }
        }




    public void Registro3(View view){
        Intent reg3 = new Intent(this, Registro.class);
        startActivity(reg3);
    }
    public void Salir3(View view){
        Intent sal3 = new Intent(this, MainActivity.class);
        startActivity(sal3);
    }
}
