package com.example.examenfinaljunioangelrosario

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.examenfinaljunioangelrosario.data.RefugiosDatabase
import com.example.examenfinaljunioangelrosario.databinding.ActivityFragmentoEstadoBinding

class FragmentoEstado : Fragment() {
    private var _binding: ActivityFragmentoEstadoBinding?=null
    private val binding get()= _binding!!
    private lateinit var db: RefugiosDatabase
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = ActivityFragmentoEstadoBinding.inflate(inflater, container, false)
        // Infla el layout del fragment utilizando viewBinding.

        return binding.root
        // Devuelve la vista raíz para que se muestre en la pantalla.
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        db= RefugiosDatabase.getDatabase(requireContext())
        val id= arguments?.getString("id")?: "Id no disponible"
        val refugio=db.RefugioDAO().getRefugioById(id.toInt())
        binding.etNombre.setText ( refugio?.nombre)
        binding.etDireccion.setText(refugio?.direccion)
        binding.etEstado.setText(refugio?.abierto.toString())
        binding.etTipo.setText(refugio?.tipo)
        binding.etOcupacion.setText(refugio?.ocupacionActual.toString())
        binding.etAforoMax.setText(refugio?.aforoMaximo.toString())
    }
}