package br.edu.fatecpg.applistatarefas.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.edu.fatecpg.applistatarefas.R
import br.edu.fatecpg.applistatarefas.model.Tarefa

class TarefaAdapter(private val listaTarefas: List<Tarefa>) :
    RecyclerView.Adapter<TarefaAdapter.TarefaViewHolder>() {

    class TarefaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nome: TextView = view.findViewById(R.id.txv_nome_tarefa)
        val descricao: TextView = view.findViewById(R.id.txv_desc_tarefa)
        val status: TextView = view.findViewById(R.id.txv_status)
        val btnConcluir: Button = view.findViewById(R.id.btn_concluir)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TarefaViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tarefa, parent, false)
        return TarefaViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: TarefaViewHolder, position: Int) {
        val tarefa = listaTarefas[position]
        holder.nome.text = tarefa.nome
        holder.descricao.text = tarefa.descricao
        holder.status.text = if (tarefa.concluida) "Concluída" else "Pendente"

        holder.btnConcluir.setOnClickListener {
            tarefa.concluida = true
            notifyItemChanged(position)
        }
    }

    override fun getItemCount() = listaTarefas.size
}
