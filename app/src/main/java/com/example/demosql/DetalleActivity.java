package com.example.demosql;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class DetalleActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //2.- OBTENER DATOS DESDE INTENT
        String ID_ELEMENTO = getIntent().getStringExtra("ID");

        Estudiante objeto_estudiante = new Estudiante();

        //Conectar con Firebase y obtener objeto estudiante
        FirebaseFirestore db_firebase = FirebaseFirestore.getInstance();
        db_firebase.collection("estudiantes").document(ID_ELEMENTO).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                if (task.isSuccessful())
                {
                    DocumentSnapshot documento = task.getResult();
                    objeto_estudiante.ID = documento.getString("ID");
                    objeto_estudiante.NOMBRE = documento.getString("NOMBRE");
                    objeto_estudiante.APELLIDOS = documento.getString("APELLIDOS");
                    objeto_estudiante.EDAD = documento.getLong("EDAD").intValue();

                    //7 Cargar informacion a UI
                    //cajas de texto
                    TextView detalle_id = findViewById(R.id.detalle_id);
                    TextView detalle_nombre = findViewById(R.id.detalle_nombre);
                    TextView detalle_apellido = findViewById(R.id.detalle_apellido);
                    TextView detalle_edad = findViewById(R.id.detalle_edad);

                    //botones
                    Button boton_volver = findViewById(R.id.boton_detalle);
                    Button boton_editar = findViewById(R.id.boton_editar);
                    Button boton_eliminar = findViewById(R.id.boton_eliminar);

                    //cargar informacion a cajas de texto
                    detalle_id.setText("ID : "+objeto_estudiante.ID);
                    detalle_nombre.setText("NOMBRE : "+objeto_estudiante.NOMBRE);
                    detalle_apellido.setText("APELLIDOS : "+objeto_estudiante.APELLIDOS);
                    detalle_edad.setText("EDAD : "+objeto_estudiante.EDAD);

                    //Clicks de los botones
                    boton_volver.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent intent_listar = new Intent(DetalleActivity.this, MainActivity.class);
                            startActivity(intent_listar);
                        }
                    });

                    boton_editar.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent intent_editar = new Intent(DetalleActivity.this, EditarActivity.class );
                            intent_editar.putExtra("ID", ID_ELEMENTO );
                            startActivity(intent_editar);
                        }
                    });

                    boton_eliminar.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            //Crear sql para eliminar
                            db_firebase.collection("estudiantes").document(ID_ELEMENTO).delete();

                            //Redireccionar a Listar
                            Intent  intent = new Intent(DetalleActivity.this , MainActivity.class);
                            startActivity(intent);
                        }
                    });
                }
                else
                {
                    //error
                }
            }
        });




    }
}