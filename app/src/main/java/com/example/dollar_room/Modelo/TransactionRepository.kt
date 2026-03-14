package com.example.dollar_room.Modelo

import com.example.dollar_room.Modelo.Local.DollarTransaction
import com.example.dollar_room.Modelo.Local.DollarTransactionDao

class TransactionRepository(private val dao: DollarTransactionDao){

    suspend fun insertTransaction(transaction: DollarTransaction){

        dao.insertTransaction(transaction)
    }

    suspend fun getAllTransactions(): List<DollarTransaction>{
        return dao.getAllTransactions()
    }

}