package br.edu.fatecpg.applistatarefas.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.edu.fatecpg.applistatarefas.R
import br.edu.fatecpg.applistatarefas.adapter.TarefaAdapter
import br.edu.fatecpg.applistatarefas.model.TarefaDaoImpl

class ListaTarefasActivity : AppCompatActivity(R.layout.activity_lista_tarefas) {
    private val dao = TarefaDaoImpl()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val rvFilmes = findViewById<RecyclerView>(R.id.rv_tarefas)
        rvFilmes.layoutManager = LinearLayoutManager(this)
        rvFilmes.adapter = TarefaAdapter(dao.listar())
    }
}