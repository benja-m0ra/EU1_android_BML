package com.example.my_eu3_pw22

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.my_eu3_pw22.model.CuentaMesa
import com.example.my_eu3_pw22.model.ItemMenu
import com.example.my_eu3_pw22.model.ItemMesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var cuenta: CuentaMesa

    // Variables para los 3 platos
    private lateinit var itemCompleto: ItemMesa
    private lateinit var itemPorotos: ItemMesa
    private lateinit var itemSalmon: ItemMesa

    // Variables de UI para los 3 platos
    private lateinit var etCompleto: EditText
    private lateinit var tvSubtotalCompleto: TextView
    private lateinit var etPorotos: EditText
    private lateinit var tvSubtotalPorotos: TextView
    private lateinit var etSalmon: EditText
    private lateinit var tvSubtotalSalmon: TextView

    // Totales
    private lateinit var tvComidaTotal: TextView
    private lateinit var tvPropinaTotal: TextView
    private lateinit var tvTotalFinal: TextView
    private lateinit var swPropina: Switch

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Inicializar el menú
        val menuCompleto = ItemMenu("Completo Italiano", "2500")
        val menuPorotos = ItemMenu("Plato de Porotos", "4500")
        val menuSalmon = ItemMenu("Salmón a la Plancha", "11000")

        itemCompleto = ItemMesa(menuCompleto, 0)
        itemPorotos = ItemMesa(menuPorotos, 0)
        itemSalmon = ItemMesa(menuSalmon, 0)


        cuenta = CuentaMesa(1)
        cuenta.agregarItem(itemCompleto)
        cuenta.agregarItem(itemPorotos)
        cuenta.agregarItem(itemSalmon)


        etCompleto = findViewById(R.id.etCompletoCant)
        tvSubtotalCompleto = findViewById(R.id.tvCompletoSubtotal)

        etPorotos = findViewById(R.id.etPorotosCant)
        tvSubtotalPorotos = findViewById(R.id.tvPorotosSubtotal)

        etSalmon = findViewById(R.id.etSalmonCant)
        tvSubtotalSalmon = findViewById(R.id.tvSalmonSubtotal)

        tvComidaTotal = findViewById(R.id.tvComidaTotal)
        tvPropinaTotal = findViewById(R.id.tvPropinaTotal)
        tvTotalFinal = findViewById(R.id.tvTotalFinal)
        swPropina = findViewById(R.id.swPropina)

        // 3. Activar los listeners
        configurarEventos()
        actualizarMontos()
    }

    private fun configurarEventos() {
        // Completo
        etCompleto.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                itemCompleto.cantidad = s.toString().toIntOrNull() ?: 0
                actualizarMontos()
            }
        })

        //  Porotos
        etPorotos.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                itemPorotos.cantidad = s.toString().toIntOrNull() ?: 0
                actualizarMontos()
            }
        })

        //  Salmón
        etSalmon.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                itemSalmon.cantidad = s.toString().toIntOrNull() ?: 0
                actualizarMontos()
            }
        })

        //  Propina
        swPropina.setOnCheckedChangeListener { _, isChecked ->
            cuenta.aceptaPropina = isChecked
            actualizarMontos()
        }
    }

    private fun actualizarMontos() {
        val formatter = NumberFormat.getCurrencyInstance(Locale("es", "CL"))

        // Actualizar los 3 subtotales individuales
        tvSubtotalCompleto.text = formatter.format(itemCompleto.calcularSubtotal())
        tvSubtotalPorotos.text = formatter.format(itemPorotos.calcularSubtotal())
        tvSubtotalSalmon.text = formatter.format(itemSalmon.calcularSubtotal())

        // El objeto CuentaMesa hace todo el trabajo pesado automáticamente
        tvComidaTotal.text = formatter.format(cuenta.calcularTotalSinPropina())
        tvPropinaTotal.text = formatter.format(cuenta.calcularPropina())
        tvTotalFinal.text = formatter.format(cuenta.calcularTotalConPropina())
    }
}