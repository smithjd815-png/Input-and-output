package com.example.inputandoutput

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    @SuppressLint("WrongViewCast", "MissingInflatedId", "UseSwitchCompatOrMaterialCode")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //Button using ID
        val clickButton = findViewById<Button>(R.id.clickButton)

        //Adding code to Button
        clickButton?.setOnClickListener{
            Toast.makeText(this@MainActivity,"Button clicked!",
                Toast.LENGTH_LONG).show()


        }
        setContentView(R.layout.activity_main)

        val helloText = findViewById<EditText>(R.id.helloText)
        val switchZulu = findViewById<Switch>(R.id.switchZulu)
        val nameText =findViewById<TextView>(R.id.nameText)

        //Add code to button after it been clicked
        clickButton.setOnClickListener {
            helloText.text = "Welcome, ${nameText.text}!"

            val switchZulu = findViewById<Switch>(R.id.switchZulu)

            clickButton?.setOnClickListener{
               var greeting : String
               val zulu : Boolean = switchZulu.isChecked
               val age = 20
               if (zulu) {
                   greeting = "Sawubona, ${nameText}!"
               }
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}