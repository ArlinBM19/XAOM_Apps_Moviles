package com.alan.tienda_ropa

import android.os.Bundle
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ShoppingBagActivity : AppCompatActivity() {

    // Declaración de variables
    private lateinit var searchButton: ImageButton
    private lateinit var profileButton: ImageButton
    private lateinit var bagButton: ImageButton
    private lateinit var menuButton: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shopping_bag) // Asegúrate que el nombre coincida con el XML

        // Inicialización de vistas
        searchButton = findViewById(R.id.searchButton)
        profileButton = findViewById(R.id.profileButton)
        bagButton = findViewById(R.id.bagButton)
        menuButton = findViewById(R.id.menuButton)

        // Configuración de listeners
        setupListeners()
    }

    private fun setupListeners() {
        searchButton.setOnClickListener {
            Toast.makeText(this, "Buscar productos", Toast.LENGTH_SHORT).show()
            // Aquí podrías abrir la actividad de búsqueda
        }

        profileButton.setOnClickListener {
            Toast.makeText(this, "Abrir perfil", Toast.LENGTH_SHORT).show()
            // Aquí podrías abrir la actividad de perfil del usuario
        }

        bagButton.setOnClickListener {
            Toast.makeText(this, "Ya estás en Shopping Bag", Toast.LENGTH_SHORT).show()
            // Podrías actualizar la bolsa o mostrar más detalles
        }

        menuButton.setOnClickListener {
            Toast.makeText(this, "Abrir menú", Toast.LENGTH_SHORT).show()
            // Aquí podrías abrir un DrawerLayout o un menú de opciones
        }
    }
}
