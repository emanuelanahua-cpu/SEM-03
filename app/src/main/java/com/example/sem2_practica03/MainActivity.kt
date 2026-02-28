package com.example.sem2_practica03

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val miboton: MaterialButton = findViewById(R.id.mi_boton)
        val fadAdd: FloatingActionButton = findViewById(R.id.fab_add)
        val textInputEditText: TextInputEditText = findViewById(R.id.text_input_edit_text)

        miboton.setOnClickListener {
            val nombre = textInputEditText.text.toString()
            Toast.makeText(this,"hola,$nombre", Toast.LENGTH_SHORT).show()
        }

        fadAdd.setOnClickListener {
            Toast.makeText(this,"Accion principal ejecutada!", Toast.LENGTH_SHORT).show()
        }

    }
}