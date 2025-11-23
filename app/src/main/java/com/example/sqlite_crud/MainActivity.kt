package com.example.sqlite_crud

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast
import androidx.compose.material3.Button
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
         val btn1=findViewById<Button>(R.id.btnAdd)
        val btnView=findViewById<Button>(R.id.btnView)
        val btnDelete=findViewById<Button>(R.id.btnDelete)
        val btnUpdate=findViewById<Button>(R.id.btnUpdate)
        val Name=findViewById<EditText>(R.id.Name)
        val Email=findViewById<EditText>(R.id.Email)
        val Id=findViewById<EditText>(R.id.Id)
        val Result =findViewById<TextView>(R.id.Result)
        db = DatabaseHelper(this)

        // ADD
        btn1.setOnClickListener {
            val name = Name.text.toString()
            val email = Email.text.toString()

            if (name.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Enter name and email", Toast.LENGTH_SHORT).show()
            } else {
                if (db.insertUser(name, email))
                    Toast.makeText(this, "Added", Toast.LENGTH_SHORT).show()
                else
                    Toast.makeText(this, "Failed", Toast.LENGTH_SHORT).show()
            }
        }

        // VIEW ALL
        btnView.setOnClickListener {
            val data = db.getAllUsers()
            Result.text = data.ifEmpty { "No data found" }
        }

        // UPDATE
        btnUpdate.setOnClickListener {
            val id = Id.text.toString().toIntOrNull()
            val name = Name.text.toString()
            val email = Email.text.toString()

            if (id == null) {
                Toast.makeText(this, "Enter ID", Toast.LENGTH_SHORT).show()
            } else {
                if (db.updateUser(id, name, email))
                    Toast.makeText(this, "Updated", Toast.LENGTH_SHORT).show()
                else
                    Toast.makeText(this, "Failed", Toast.LENGTH_SHORT).show()
            }
        }

        // DELETE
        btnDelete.setOnClickListener {
            val id = Id.text.toString().toIntOrNull()

            if (id == null) {
                Toast.makeText(this, "Enter ID", Toast.LENGTH_SHORT).show()
            } else {
                if (db.deleteUser(id))
                    Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show()
                else
                    Toast.makeText(this, "Failed", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

