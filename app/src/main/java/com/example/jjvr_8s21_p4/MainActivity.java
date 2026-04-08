package com.example.jjvr_8s21_p4;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;

public class MainActivity extends AppCompatActivity {

    EditText txtNombre, txtEdad, txtCorreo, txtJson;
    Button btnAJson, btnAObjeto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Vinculamos la interfaz
        txtNombre = findViewById(R.id.txtNombre);
        txtEdad = findViewById(R.id.txtEdad);
        txtCorreo = findViewById(R.id.txtCorreo);
        txtJson = findViewById(R.id.txtJson);
        btnAJson = findViewById(R.id.btnAJson);
        btnAObjeto = findViewById(R.id.btnAObjeto);

        // Botón 1: Crear JSON y guardar en archivo
        btnAJson.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarJsonEnArchivo();
            }
        });

        // Botón 2: Leer archivo y convertir a Objeto
        btnAObjeto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cargarJsonDesdeArchivo();
            }
        });
    }

    private void guardarJsonEnArchivo() {
        String nombre = txtNombre.getText().toString();
        String edadStr = txtEdad.getText().toString();
        String correo = txtCorreo.getText().toString();

        if (nombre.isEmpty() || edadStr.isEmpty() || correo.isEmpty()) {
            Toast.makeText(this, "Llena todos los campos primero", Toast.LENGTH_SHORT).show();
            return;
        }

        Datos datos = new Datos(nombre, Integer.parseInt(edadStr), correo);
        Gson gson = new Gson();
        String jsonString = gson.toJson(datos);

        txtJson.setText(jsonString);

        try {
            FileOutputStream fos = openFileOutput("datos.txt", Context.MODE_PRIVATE);
            fos.write(jsonString.getBytes());
            fos.close();
            Toast.makeText(this, "Guardado en datos.txt correctamente", Toast.LENGTH_SHORT).show();

            // Limpiamos los campos para probar que cargue bien al picarle al otro botón
            txtNombre.setText("");
            txtEdad.setText("");
            txtCorreo.setText("");

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error al guardar el archivo", Toast.LENGTH_SHORT).show();
        }
    }

    private void cargarJsonDesdeArchivo() {
        try {
            FileInputStream fis = openFileInput("datos.txt");
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader br = new BufferedReader(isr);
            StringBuilder sb = new StringBuilder();
            String linea;

            while ((linea = br.readLine()) != null) {
                sb.append(linea);
            }
            fis.close();

            String jsonCargado = sb.toString();

            Gson gson = new Gson();
            Datos datosCargados = gson.fromJson(jsonCargado, Datos.class);

            // Volvemos a llenar los cuadros de texto
            txtNombre.setText(datosCargados.getNombre());
            txtEdad.setText(String.valueOf(datosCargados.getEdad()));
            txtCorreo.setText(datosCargados.getCorreo());
            txtJson.setText(jsonCargado);

            Toast.makeText(this, "Objeto recuperado del archivo", Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Aún no hay ningún archivo guardado", Toast.LENGTH_SHORT).show();
        }
    }
}