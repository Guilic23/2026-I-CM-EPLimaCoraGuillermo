package com.example.primerejerciciocm_limacoraguillermo

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Spinner
import android.widget.TableLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val codTrabajador = findViewById<EditText>(R.id.edCodTrabajador)
        val edadTraba = findViewById<EditText>(R.id.edEdad)
        val nombreTrabajador = findViewById<EditText>(R.id.edNombreTrabajador)
        val apellidoTrabajador = findViewById<EditText>(R.id.edApellido)
        val cbSegundoNombre = findViewById<CheckBox>(R.id.cbSegundoNombre)
        val edSegundoNombre = findViewById<EditText>(R.id.edSegundoNomnre)
        val textodeCampotrabajador = findViewById<TextView>(R.id.tvCargo)



        edSegundoNombre.isEnabled=false

        val spAreaTrabajador = findViewById<Spinner>(R.id.spArea)
        val listaAreas = listOf("--seleccione una opcion--","Recursoshumanos","Sistemas","Vendedor")
        val adapter = ArrayAdapter(this,android.R.layout.simple_spinner_item,listaAreas)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spAreaTrabajador.adapter=adapter

        val btnTerminar = findViewById<Button>(R.id.btnTerminar)


        cbSegundoNombre.setOnClickListener {
            edSegundoNombre.isEnabled = cbSegundoNombre.isChecked
        }

        btnTerminar.setOnClickListener {


            val codigodeltrabajador = codTrabajador.text.toString()
            val textonombredeltrabajador = nombreTrabajador.text.toString()
            val textosegundonombre = edSegundoNombre.text.toString()
            val apellidotrabajador = apellidoTrabajador.text.toString()
            val edadtrabajdor = edadTraba.text.toString()


            if (codigodeltrabajador.isNotEmpty() && textonombredeltrabajador.isNotEmpty() && apellidotrabajador.isNotEmpty() && edadtrabajdor.isNotEmpty()
                && (spAreaTrabajador.selectedItemPosition>0)) {
                val intnet = Intent(this, SegundaActividad::class.java)
                startActivity(intnet)
            }

        }


        if(spAreaTrabajador.selectedItemPosition==1){
            textodeCampotrabajador.text="Ingrese el campo que ocupe para el area de Recursos Humanos :"

        }else if(spAreaTrabajador.selectedItemPosition==2){
            textodeCampotrabajador.text="Ingrese el campo que ocupe para el area de Sistemas :"}
        else if(spAreaTrabajador.selectedItemPosition==3){
            textodeCampotrabajador.text="Ingrese el campo que ocupe para el area de Vendedor :"}

    }
}