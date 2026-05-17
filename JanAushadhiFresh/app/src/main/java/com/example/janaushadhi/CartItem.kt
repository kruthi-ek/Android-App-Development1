package com.example.janaushadhi

import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

data class CartItem(

    val name: String,
    val price: String,
    val image: Int

) {

    var quantity by mutableIntStateOf(1)

}