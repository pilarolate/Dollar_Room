package com.example.dollar_room.View

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.dollar_room.Modelo.Local.AppDatabase
import com.example.dollar_room.Modelo.TransactionRepository
import com.example.dollar_room.ViewModel.TransactionViewModel
import com.example.dollar_room.ViewModel.TransactionViewModelFactory
import com.example.dollar_room.databinding.FragmentFirstBinding

class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null

    private val binding get() = _binding!!

    // Adapter para RecyclerView
    private val adapter= TransactionAdapter()

    // Repository y ViewModel
    private lateinit var repository: TransactionRepository

    private val viewModel : TransactionViewModel by viewModels {

        TransactionViewModelFactory(repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

    // Inicializamos Repository usando la instancia singleton de AppDatabase
        repository = TransactionRepository(AppDatabase.getDataBase(requireContext()).dollarTransactionDao())

        // configuraciones del rv
        binding.transactionRecyclerView.layoutManager= LinearLayoutManager( requireContext())
        binding.transactionRecyclerView.adapter = adapter

        // observamos los cambios en liveData  desde transacciones

        viewModel.transactions.observe(viewLifecycleOwner){

                list ->

            adapter.submitList(list)
        }

        viewModel.loadTransactions()

        // btn comprar

        binding.buyButton.setOnClickListener {handleTransaction("BUY") }

        // Bton vender

        binding.sellButton.setOnClickListener { handleTransaction("SELL") }

    }

    private fun handleTransaction(type :String){

        val amountText= binding.amountEditText.text.toString()
        if (amountText.isEmpty()) {
            Toast.makeText(requireContext(), "Ingrese un monto", Toast.LENGTH_SHORT).show()
            return
        }

        val amount = amountText.toDouble()
        // guadando en la bd
        viewModel.addTransaction(type,amount)  //agrega al repositorio y actualiza LiveData
        binding.amountEditText.text.clear()
        Toast.makeText(requireContext(), "$type $amount USD registrado", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}