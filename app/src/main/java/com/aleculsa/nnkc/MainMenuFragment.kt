package com.aleculsa.nnkc

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.aleculsa.nnkc.databinding.FragmentMainMenuBinding

class MainMenuFragment : Fragment() {

    private var _binding: FragmentMainMenuBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMainMenuBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.eduardoCard.setOnClickListener {
            findNavController().navigate(R.id.action_mainMenuFragment_to_eduardoProfileFragment)
        }

        binding.alexisCard.setOnClickListener {
            findNavController().navigate(R.id.action_mainMenuFragment_to_alexisProfileFragment)
        }

        binding.httpRequestsCard.setOnClickListener {
            findNavController().navigate(R.id.action_mainMenuFragment_to_httpRequestsFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}