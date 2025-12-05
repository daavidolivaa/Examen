package es.etg.pmpm.rap.examen

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {

    companion object {
        const val NOMBRE = "nombre"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        val nombre = leer()
        if (nombre != null){
            val tvNombre = findViewById<TextView>(R.id.tvNombre).setText(nombre)
        }
        val btnEntrar = findViewById<View>(R.id.btnEntrar)
        btnEntrar.setOnClickListener {
            guardar()
            entrar()
        }
    }
    fun guardar(){
        val nombre = findViewById<TextView>(R.id.tvNombre).text.toString()
        val sharedPref = getPreferences(MODE_PRIVATE)
        sharedPref.edit().putString(NOMBRE, nombre).apply()
    }
    fun leer(): String?{
        val sharedPref = getPreferences(MODE_PRIVATE)
        val nombre = sharedPref.getString(NOMBRE, "")
        return nombre
    }

    fun entrar(){
        val nombre = leer()
        val intent = Intent(this, ListActivity:: class.java)
        intent.putExtra(NOMBRE, nombre)
        startActivity(intent)
    }

}