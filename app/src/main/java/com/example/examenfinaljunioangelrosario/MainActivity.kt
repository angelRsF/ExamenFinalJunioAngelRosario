package com.example.examenfinaljunioangelrosario

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.examenfinaljunioangelrosario.Model.Refugio
import com.example.examenfinaljunioangelrosario.adapter.RefugioAdapter
import com.example.examenfinaljunioangelrosario.data.RefugiosDatabase
import com.example.examenfinaljunioangelrosario.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var db: RefugiosDatabase
    private lateinit var adapter: RefugioAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db = RefugiosDatabase.getDatabase(this)
        setSupportActionBar(binding.toolbar)
        setupRecyclerView()

        val refugio=db.RefugioDAO().getRefugioById(1)
        binding.btnDetalle.setOnClickListener {
            val intent= Intent(this, DetalleRefugioActivity::class.java)
            intent.putExtra("id", refugio?.id ?: 0)
            startActivity(intent)
        }
    }
    @SuppressLint("ResourceAsColor")
    override fun onResume(){
        super.onResume()
        val id=intent.getStringExtra("id")
        val refugio= db.RefugioDAO().getRefugioById(id?.toInt() ?: 0)
        val estadoRefugio=refugio?.abierto
        if(estadoRefugio==true){
            binding.root.setBackgroundColor(android.R.color.holo_green_light)
        }else{
            binding.root.setBackgroundColor(android.R.color.holo_red_light)
        }
        setupRecyclerView()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        val inflater: MenuInflater = menuInflater
        inflater.inflate(R.menu.menu, menu)
        return true
    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Handle item selection
        return when (item.itemId) {
            R.id.itemEditarPerfil -> {
                irARegistroActivity()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
    private fun irARegistroActivity() {
        val intent =Intent(this, RegistroActivity::class.java)
        startActivity(intent)
    }
    private fun setupRecyclerView() {
        adapter = RefugioAdapter(
            listaRefugios = emptyList(),
            onItemClick = { refugio ->
                // Navegar al detalle del espectáculo
                navegarADetalle(refugio)},
        )
        binding.recyclerViewRefugios.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this.adapter
        }
    }
    private fun navegarADetalle(refugio: Refugio?) {
        // Crear bundle con el ID del espectáculo
    }

    }
