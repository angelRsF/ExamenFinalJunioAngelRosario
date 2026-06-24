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
import com.example.examenfinaljunioangelrosario.databinding.ActivityFragmentoUbicacionBinding

class FragmentoUbicacion : Fragment() {
    private var _binding: ActivityFragmentoUbicacionBinding? = null
    private val binding get() = _binding!!
    private lateinit var db: RefugiosDatabase

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = ActivityFragmentoUbicacionBinding.inflate(inflater, container, false)
        // Infla el layout del fragment utilizando viewBinding.

        return binding.root
        // Devuelve la vista raíz para que se muestre en la pantalla.
    }


}
