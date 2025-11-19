package com.example.ca

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    lateinit var sa: EditText
    lateinit var sb: EditText
    lateinit var sc: EditText
    lateinit var B: Button
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        sa=findViewById(R.id.s1)
        sb=findViewById(R.id.s2)
        sc=findViewById(R.id.s3)
        B=findViewById(R.id.b1)
        B.setOnClickListener {
            var a=sa.text.toString().toFloat()
            var b=sb.text.toString().toFloat()
            var c=sc.text.toString().toFloat()
            var res=((a+b+c)/3)
            var res1=res.toString()
            Toast.makeText(this, res1, Toast.LENGTH_SHORT).show()

        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}

private fun ERROR.show() {
    TODO("Not yet implemented")
}

annotation class ERROR
