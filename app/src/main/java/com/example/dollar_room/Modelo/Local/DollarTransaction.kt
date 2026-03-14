package com.example.dollar_room.Modelo.Local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "dollar_transactions")
data class DollarTransaction (

    @PrimaryKey(autoGenerate = true)
    val id : Int = 0,
    val type : String, //BUY O SELL
    val amount : Double,
    val timestamp : Long = System.currentTimeMillis() //Para obtener la hora del sistema

)