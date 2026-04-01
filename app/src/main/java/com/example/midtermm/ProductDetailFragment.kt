package com.example.midtermandroid.fragments

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.midtermandroid.R
import com.example.midtermandroid.databinding.FragmentProductDetailBinding

class ProductDetailFragment : Fragment(R.layout.fragment_product_detail) {

    private var _binding: FragmentProductDetailBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentProductDetailBinding.bind(view)

        val name = arguments?.getString("name")
        val price = arguments?.getInt("price")
        val description = arguments?.getString("description")

        binding.tvDetailName.text = "Name: $name"
        binding.tvDetailPrice.text = "Price: ${price}$"
        binding.tvDetailDescription.text = "Description: $description"

        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}