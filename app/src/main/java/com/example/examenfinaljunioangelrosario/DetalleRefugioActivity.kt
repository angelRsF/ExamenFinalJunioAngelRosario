package com.example.examenfinaljunioangelrosario

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.commit
import com.example.examenfinaljunioangelrosario.databinding.ActivityDetalleRefugioBinding

class DetalleRefugioActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetalleRefugioBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetalleRefugioBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val fragmentoEstado = FragmentoEstado()
        val id = intent.getStringExtra("id")
        val bundle = Bundle().apply {
            putString("id", id)
        }
        if (savedInstanceState == null) {
            fragmentoEstado.arguments = bundle
            // Transacción de fragmentos usando la extensión "commit" de fragment-ktx.
            supportFragmentManager.commit {
                // Se coloca FragmentA en el contenedor containerFragmentoA.
                // replace() elimina cualquier fragmento previo en ese contenedor.
                replace(R.id.containerFragmentoA, fragmentoEstado)

            }

        }
    }
}