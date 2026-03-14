package com.example.dollar_room.Modelo.Local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface DollarTransactionDao {

    @Insert
    suspend fun insertTransaction(transactionDao: DollarTransaction)

    @Query("SELECT * FROM dollar_transactions ORDER BY timestamp DESC")
    suspend fun getAllTransactions(): List<DollarTransaction>

}