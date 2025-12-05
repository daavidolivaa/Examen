package es.etg.pmpm.rap.examen

import android.content.ClipData
import android.os.Bundle
import android.util.EventLogTags
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.view.menu.MenuView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListActivity : AppCompatActivity() {
    companion object {
        const val NOMBRE = "nombre"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_list)

        val tvNombre = findViewById<TextView>(R.id.tvNombre2)
        val btnVolver = findViewById<Button>(R.id.btnVolver)
        val nombre = intent.getStringExtra(NOMBRE)
        tvNombre.text = nombre
        btnVolver.setOnClickListener { finish() }



      //  val data = ArrayList < ClipData.ItemViewModel>()
     //   for (i in 1..10){
      //      val descripcion = "Descripcion elemento $"
        //    data.add(ItemViewModel(descripcion))
        // }
        // val adapter = DataAdapter(data)
        //val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        // recyclerView.layoutManager = LinearLayoutManager(this)
        // recyclerView.adapter = adapter
        //adapter.setOnClickListener(object):
      //DataAdapter.OnClickListener{
        //     override fun onClick(position: Int, model: ItemViewModel){}
        // }
    }
}