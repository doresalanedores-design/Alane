package com.alane

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat

class MainActivity : AppCompatActivity() {
    
    private lateinit var injectionManager: InjectionManager
    private var modules = mutableMapOf<String, Boolean>()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        injectionManager = InjectionManager(this)
        
        setupUI()
        loadModules()
    }
    
    private fun setupUI() {
        // Botão de Configurações
        val btnConfig = findViewById<Button>(R.id.btn_config)
        btnConfig.setOnClickListener {
            startActivity(Intent(this, ConfigActivity::class.java))
        }
        
        // Status de conexão
        val tvStatus = findViewById<TextView>(R.id.tv_status)
        updateStatusUI(tvStatus)
        
        // Container de módulos
        val containerModules = findViewById<LinearLayout>(R.id.container_modules)
        
        // Botão injetar
        val btnInject = findViewById<Button>(R.id.btn_inject)
        btnInject.setOnClickListener {
            injectModules()
        }
    }
    
    private fun loadModules() {
        // Exemplo de módulos disponíveis
        modules["Módulo 1"] = false
        modules["Módulo 2"] = false
        modules["Módulo 3"] = false
        modules["Módulo 4"] = false
        
        displayModules()
    }
    
    private fun displayModules() {
        val container = findViewById<LinearLayout>(R.id.container_modules)
        container.removeAllViews()
        
        for ((moduleName, isEnabled) in modules) {
            val switch = SwitchCompat(this).apply {
                text = moduleName
                isChecked = isEnabled
                setOnCheckedChangeListener { _, isChecked ->
                    modules[moduleName] = isChecked
                }
            }
            container.addView(switch)
        }
    }
    
    private fun injectModules() {
        val activeModules = modules.filter { it.value }.keys.toList()
        
        if (activeModules.isEmpty()) {
            showMessage("Nenhum módulo selecionado!")
            return
        }
        
        injectionManager.injectModules(activeModules)
        showMessage("Injetando ${activeModules.size} módulo(s)...")
    }
    
    private fun updateStatusUI(tvStatus: TextView) {
        if (injectionManager.isConnected()) {
            tvStatus.text = "🟢 Conectado"
            tvStatus.setTextColor(android.graphics.Color.GREEN)
        } else {
            tvStatus.text = "🔴 Desconectado"
            tvStatus.setTextColor(android.graphics.Color.RED)
        }
    }
    
    private fun showMessage(message: String) {
        android.widget.Toast.makeText(this, message, android.widget.Toast.LENGTH_SHORT).show()
    }
}
