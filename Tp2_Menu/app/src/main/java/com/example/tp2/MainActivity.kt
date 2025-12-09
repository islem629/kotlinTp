package com.example.tp2

import android.os.Bundle
import android.view.*
import android.widget.Button
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var emailText: TextView
    private lateinit var popupButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        emailText = findViewById(R.id.emailText)
        popupButton = findViewById(R.id.popupButton)

        // Associer menu contextuel au TextView
        registerForContextMenu(emailText)

        // Bouton pour afficher le PopupMenu
        popupButton.setOnClickListener {
            val popup = PopupMenu(this, it)
            menuInflater.inflate(R.menu.popup_menu, popup.menu)
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.popup_item1 -> {
                        Toast.makeText(this, "Popup Option 1", Toast.LENGTH_SHORT).show()
                        true
                    }
                    R.id.popup_item2 -> {
                        Toast.makeText(this, "Popup Option 2", Toast.LENGTH_SHORT).show()
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }

    // Créer le menu d’options
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu, menu)
        menuInflater.inflate(R.menu.submenu, menu) // inclure le sous-menu couleur
        return true
    }

    // Gérer clics sur le menu d’options
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_search -> {
                Toast.makeText(this, "Menu search sélectionné", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.menu_exit -> {
                finish()
                true
            }
            R.id.color_red -> {
                item.isChecked = true
                Toast.makeText(this, "Rouge sélectionné", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.color_blue -> {
                item.isChecked = true
                Toast.makeText(this, "Bleu sélectionné", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    // Créer le menu contextuel
    override fun onCreateContextMenu(
        menu: ContextMenu,
        v: View,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)
        menuInflater.inflate(R.menu.contenu_menu, menu) // fichier contextmenu.xml
        menu.setHeaderTitle("Context Menu")
    }

    // Gérer clics sur le menu contextuel
    override fun onContextItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.context_edit -> {
                Toast.makeText(this, "Edit sélectionné", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.context_delete -> {
                Toast.makeText(this, "Delete sélectionné", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onContextItemSelected(item)
        }
    }
}
