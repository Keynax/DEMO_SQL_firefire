package com.example.demosql;

import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class AgregarActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_agregar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //2.- Asociar Boton
        Button boton_agregar = findViewById(R.id.boton_editar);

        boton_agregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Cuando se presione agregar

                //obtener valores de input
                EditText input_nombre = findViewById(R.id.input_nombre);
                EditText input_apellidos = findViewById(R.id.input_apellidos);
                EditText input_edad = findViewById(R.id.input_edad);

                //Crear INSERT para nuestra base de datos

                //obtener valores de input
                String nombre = input_nombre.getText().toString();
                String apellido = input_apellidos.getText().toString();
                String edad = input_edad.getText().toString();

                //Agregar documento a Firestore
                FirebaseFirestore db_firebase = FirebaseFirestore.getInstance();

                //crear un ID unico en firestore para nuestro documento
                CollectionReference collecion_estudiantes =  db_firebase.collection("estudiantes");
                DocumentReference documento_estudiante = collecion_estudiantes.document(); //generar un nuevo "documento" que generara nuestra ID
                String documentId = documento_estudiante.getId(); //generar ID para documento

                //generar objeto a almacenar en FireStore
                Map<String, Object> objeto_firestore = new HashMap<>();
                objeto_firestore.put("ID",documentId);
                objeto_firestore.put("NOMBRE", nombre);
                objeto_firestore.put("APELLIDOS", apellido);
                objeto_firestore.put("EDAD", Integer.parseInt(edad) );

                //asociar objeto a documento
                documento_estudiante.set(objeto_firestore);

                //Redireccionar a Listar
                Intent  intent = new Intent(AgregarActivity.this , MainActivity.class);
                startActivity(intent);
            }
        });


    }
}