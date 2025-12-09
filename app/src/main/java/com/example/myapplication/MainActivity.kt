package com.example.myapplication

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import android.widget.TextView
import android.widget.CheckBox


class MainActivity : AppCompatActivity() {
 private lateinit var textView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        textView = findViewById( R.id.textView5)
        var imageButton : ImageButton = findViewById( R.id.imageButton3)
        var editText : EditText = findViewById( R.id.editTextText2 )
        var checkBox : CheckBox = findViewById( R.id.checkBox2)

        imageButton.setOnClickListener {
            if (editText.text.isEmpty()){
                textView.text = "Hello,friends!"
            } else {
                textView.text = "Hello," + editText.text
            }
        }
        checkBox.setOnCheckedChangeListener { _, isChecked2 ->
            if (isChecked2){
                imageButton.setImageResource(R.drawable.bad)
            } else{
                imageButton.setImageResource(R.drawable.good)
            }


        }

    }
}