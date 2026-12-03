
package com.ejemplo.miprimeraapp

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 30, 30, 30)
            setBackgroundColor(Color.WHITE)
        }

        val titulo = TextView(this).apply {
            text = "MI PRIMERA APP"
            textSize = 28f
            setTextColor(Color.BLACK)
            gravity = Gravity.CENTER
        }

        val resultado = TextView(this).apply {
            text = "ELIGE UNA OPCIÓN"
            textSize = 24f
            setTextColor(Color.BLACK)
            gravity = Gravity.CENTER
        }

        val si = Button(this).apply {
            text = "SÍ"
            textSize = 22f
            setOnClickListener {
                resultado.text = "HAS ELEGIDO SÍ"
            }
        }

        val no = Button(this).apply {
            text = "NO"
            textSize = 22f
            setOnClickListener {
                resultado.text = "HAS ELEGIDO NO"
            }
        }

        layout.addView(titulo)
        layout.addView(resultado)
        layout.addView(si)
        layout.addView(no)

        setContentView(layout)
    }
}
