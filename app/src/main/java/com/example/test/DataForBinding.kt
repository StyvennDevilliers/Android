package com.example.test

data class DataForBinding(
    var resultatHaut: Double?,
    var resultatBas: Double?
){
    val resultatHautFormatted: String
        get()=String.format("%.2f", resultatHaut?:0.0)
    val resultatBasFormatted: String
        get()=String.format("%.2f", resultatBas?:0.0)
}
