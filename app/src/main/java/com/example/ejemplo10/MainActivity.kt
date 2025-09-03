package com.example.ejemplo10
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.ejemplo10.ui.theme.Ejemplo10Theme
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {
    private lateinit var edtNombre: EditText
    private lateinit var btnAgregar: Button
    private lateinit var txtMostrarResultado: TextView
    private lateinit var db: FirebaseFirestore //Instancia a Firestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.main_activity)
        edtNombre = findViewById(R.id.EditTextNombre)
        btnAgregar = findViewById(R.id.btnAgregar)
        txtMostrarResultado = findViewById(R.id.txtResultado)
        db = FirebaseFirestore.getInstance() //Instancia a Firestore

        btnAgregar.setOnClickListener {
            val nombre = edtNombre.text.toString().trim()
            if (nombre.isEmpty()) {
                Toast.makeText(this, "Debes ingresar un nombre obligatoriamente", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val data = hashMapOf(
                "nombre" to nombre,
                "timestamp" to System.currentTimeMillis()
            )
            db.collection("usuarios")
                .add(data)
                .addOnSuccessListener { documentReference ->
                    Toast.makeText(this, "Guardado con ID: ${documentReference.id}", Toast.LENGTH_SHORT).show()
                    edtNombre.text.clear()
                }
                .addOnFailureListener { e ->
                    Toast.makeText(this, "Error al guardar: ${e.message}", Toast.LENGTH_SHORT).show()
                }
        }

    }
}