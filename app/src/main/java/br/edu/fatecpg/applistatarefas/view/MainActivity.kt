package br.edu.fatecpg.applistatarefas.view

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.edu.fatecpg.applistatarefas.R
import br.edu.fatecpg.applistatarefas.adapter.TarefaAdapter
import br.edu.fatecpg.applistatarefas.model.Tarefa
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TarefaAdapter
    private val listaTarefas = mutableListOf<Tarefa>()

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.rv_tarefas)
        val edtNome = findViewById<EditText>(R.id.edt_nome)
        val edtDescricao = findViewById<EditText>(R.id.edt_descricao)
        val btnAdicionar = findViewById<Button>(R.id.btn_adicionar_tarefa)
        val fabAvanca = findViewById<FloatingActionButton>(R.id.fab_avanca)

        adapter = TarefaAdapter(listaTarefas)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        btnAdicionar.setOnClickListener {
            val nome = edtNome.text.toString()
            val descricao = edtDescricao.text.toString()
            if (nome.isNotEmpty() && descricao.isNotEmpty()) {
                listaTarefas.add(Tarefa(nome, descricao))
                adapter.notifyItemInserted(listaTarefas.size - 1)
                edtNome.text.clear()
                edtDescricao.text.clear()
            }
        }
        fabAvanca.setOnClickListener {
            startActivity(Intent(this, ListaTarefasActivity::class.java))
        }
    }
}