package com.example.listadetarefas

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var listaTarefas: MutableList<String>
    private lateinit var adapter: ArrayAdapter<String>
    private lateinit var audioHelper: AudioHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView = findViewById<ListView>(R.id.listTarefas)
        val btnAdicionar = findViewById<Button>(R.id.btnAdicionar)
        val btnTestarAudio = findViewById<Button>(R.id.btnTestarAudio) // botão do layout
        val txtStatus = findViewById<TextView>(R.id.txtStatus)

        listaTarefas = mutableListOf()
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, listaTarefas)
        listView.adapter = adapter

        audioHelper = AudioHelper(this)

        btnAdicionar.setOnClickListener {
            val editText = EditText(this)
            AlertDialog.Builder(this)
                .setTitle("Nova Tarefa")
                .setMessage("Digite o nome da tarefa:")
                .setView(editText)
                .setPositiveButton("Adicionar") { _, _ ->
                    val tarefa = editText.text.toString()
                    if (tarefa.isNotBlank()) {
                        listaTarefas.add(tarefa)
                        adapter.notifyDataSetChanged()
                    }
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }

        listView.setOnItemLongClickListener { _, _, position, _ ->
            AlertDialog.Builder(this)
                .setTitle("Remover tarefa")
                .setMessage("Deseja remover esta tarefa?")
                .setPositiveButton("Sim") { _, _ ->
                    listaTarefas.removeAt(position)
                    adapter.notifyDataSetChanged()
                }
                .setNegativeButton("Não", null)
                .show()
            true
        }

        btnTestarAudio.setOnClickListener {
            testarSaidaDeAudio(txtStatus)
        }
    }

    private fun testarSaidaDeAudio(txtStatus: TextView) {
        txtStatus.text = "🔊 Testando saída de áudio..."
        audioHelper.tocarSom()
        txtStatus.text = "✅ Teste de áudio concluído!"
    }

    override fun onDestroy() {
        super.onDestroy()
        audioHelper.liberarRecursos()
    }
}
