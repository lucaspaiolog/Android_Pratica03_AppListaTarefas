package br.edu.fatecpg.applistatarefas.model

data class Tarefa(
    val nome: String,
    val descricao: String,
    var concluida: Boolean = false
)
