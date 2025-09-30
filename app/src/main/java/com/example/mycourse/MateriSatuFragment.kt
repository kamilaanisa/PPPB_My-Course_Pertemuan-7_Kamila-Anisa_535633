package com.example.yourapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MateriSatuFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_materi_satu, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerMateri)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Dummy data
        val materiList = listOf(
            Materi("Activity Navigation", "How to navigate between activity with intent", "2 Sept 2025"),
            Materi("Activity Navigation", "How to navigate between activity with intent", "2 Sept 2025"),
            Materi("Activity Navigation", "How to navigate between activity with intent", "2 Sept 2025"),
            Materi("Activity Navigation", "How to navigate between activity with intent", "2 Sept 2025"),
            Materi("Activity Navigation", "How to navigate between activity with intent", "2 Sept 2025")
        )

        val adapter = MateriAdapter(materiList)
        recyclerView.adapter = adapter

        return view
    }
}
