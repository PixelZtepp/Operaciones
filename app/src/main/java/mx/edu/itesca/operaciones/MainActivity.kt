package mx.edu.itesca.operaciones

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val tipo=findViewById<TextView>(R.id.tvTipo)
        val verificar=findViewById<Button>(R.id.btnCalcular)
        val lado1=findViewById<EditText>(R.id.etLado1)
        val lado2=findViewById<EditText>(R.id.etLado2)
        val lado3=findViewById<EditText>(R.id.etLado3)

        //Programar el evento click del boton
        verificar.setOnClickListener{
            val A=lado1.text.toString().toDoubleOrNull()
            val B=lado2.text.toString().toDoubleOrNull()
            val C=lado3.text.toString().toDoubleOrNull()

            //validar vacio o nulo
            if(A==null || B==null || C==null){
                tipo.text="Ingrese valores validos"
                return@setOnClickListener
            }

            //Llamar a la funcion
            tipo.text = tipoTriangulo(A, B, C)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}

//Crear funciones
fun tipoTriangulo(lado1: Double, lado2: Double, lado3: Double): String {
    if(lado1 > 0 && lado2 > 0 && lado3 > 0){
        if (comprobarTriangulo(lado1, lado2, lado3)){
            if (lado1 == lado2 && lado1 == lado3){
                return "El triangulo es Equilatero"
            } else if ((lado1 == lado2 && lado1 != lado3) || (lado1 != lado2 && lado1 == lado3) ||
                (lado1 != lado2 && lado2 == lado3)){

                return "El triangulo es Isoceles"
            } else if (lado1 != lado2 && lado1 != lado3 && lado2 != lado3){
                return "El triangulo es Escaleno"
            }
        } else {
            return "ERROR. Los valores de los lados no pueden formar un triangulo"
        }
    } else {
        return "ERROR. Uno o mas lados tiene un valor igual a 0 o menor"
    }

    return "jaja"
}

fun comprobarTriangulo(lado1: Double, lado2: Double, lado3: Double): Boolean{
    if((lado1 + lado2 > lado3) && (lado1 + lado3 > lado2) && (lado2 + lado3 > lado1)){
        return true
    } else return false
}