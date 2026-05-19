package com.example.appprocessthread

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var txtStatus: TextView;
    private lateinit var btnProcessar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        txtStatus = findViewById(R.id.txtStatus);
        btnProcessar = findViewById(R.id.btnProcessar);

        btnProcessar.setOnClickListener {
            txtStatus.text = "Processando..."
            Thread{
                Thread.sleep(5000)
                runOnUiThread {
                    txtStatus.text = "Finalizado"
                }
            }.start()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}