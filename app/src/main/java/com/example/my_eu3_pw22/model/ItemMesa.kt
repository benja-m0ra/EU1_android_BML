package com.example.my_eu3_pw22.model

class ItemMesa(
    val itemMenu: ItemMenu,
    var cantidad: Int
) {
    fun calcularSubtotal(): Int {
        val precioInt = itemMenu.precio.toIntOrNull() ?: 0
        return precioInt * cantidad
    }
}