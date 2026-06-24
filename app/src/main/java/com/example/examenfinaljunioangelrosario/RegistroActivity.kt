package com.example.examenfinaljunioangelrosario

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.examenfinaljunioangelrosario.Model.Refugio
import com.example.examenfinaljunioangelrosario.data.RefugiosDatabase
import com.example.examenfinaljunioangelrosario.databinding.ActivityRegistroBinding
import kotlin.text.clear
import kotlin.toString

class RegistroActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegistroBinding
    private lateinit var db: RefugiosDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityRegistroBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db= RefugiosDatabase.getDatabase(this)

        binding.btnRegistrar.setOnClickListener {
            val nombre = binding.etNombre.text.toString().trim()
            val direccion = binding.etDireccion.text.toString().trim()
            val tipo = binding.etTipo.text.toString().trim()
            val aforoMax = binding.etAforoMax.text.toString().trim()
            val estado = binding.etEstado.text.toString().trim()
            val fotoUri = 0
            var boolEstado=true

            if (nombre.isEmpty() || direccion.isEmpty()|| tipo.isEmpty()){
                Toast.makeText(this, "Faltan datos por rellenar", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (aforoMax.toInt()<=0){
                Toast.makeText(this, "El aforo maximo debe ser superior a 0", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if(tipo=="interior"||tipo=="exterior") {
            }else{
                Toast.makeText(this, "Tipo solo puede ser interior o exterior", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if(estado=="abierto"||estado=="cerrado") {
            }else{
                Toast.makeText(this, "Estado solo puede ser abierto o cerrado", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if(estado=="abierto"){
                boolEstado=true
            }else{
                boolEstado=false
            }

            val refugio=Refugio(nombre=nombre, direccion = direccion, tipo = tipo, aforoMaximo = aforoMax.toInt(),abierto=boolEstado,fotoUri=fotoUri.toString(), ocupacionActual =0, longitud = null, latitud = null)
            db.RefugioDAO().insertRefugio(refugio)
            binding.etNombre.text?.clear()
            binding.etTipo.text?.clear()
            binding.etEstado.text?.clear()
            binding.etDireccion.text?.clear()
            binding.etAforoMax.text?.clear()
            Toast.makeText(this, "Usuario agregado", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("id",refugio.id)
            startActivity(intent)
        }
    }
}