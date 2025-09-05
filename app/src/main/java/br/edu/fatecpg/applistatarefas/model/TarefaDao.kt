package br.edu.fatecpg.applistatarefas.model

interface TarefaDao {
    fun adicionar(tarefa: Tarefa)
    fun listar(): List<Tarefa>
    fun concluir(index: Int)
}