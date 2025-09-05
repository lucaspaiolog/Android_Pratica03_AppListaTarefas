package br.edu.fatecpg.applistatarefas.model

class TarefaDaoImpl : TarefaDao {
    private val listaTarefas = mutableListOf<Tarefa>()

    override fun adicionar(tarefa: Tarefa) {
        listaTarefas.add(tarefa)
    }

    override fun listar(): List<Tarefa> {
        return listaTarefas
    }

    override fun concluir(index: Int) {
        if (index in listaTarefas.indices) {
            listaTarefas[index].concluida = true
        }
    }
}