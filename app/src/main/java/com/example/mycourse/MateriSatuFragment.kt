package com.example.mycourse

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mycourse.R
import com.example.mycourse.Materi
import com.example.mycourse.MateriAdapter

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
            Materi("Activity Navigation", "How to navigate between activity with intent", "2 Sept 2025"),
            Materi("Fragment Navigation", "How to navigate between fragments", "3 Sept 2025"),
            Materi("RecyclerView Tutorial", "Learn how to use RecyclerView", "4 Sept 2025"),
            Materi("ViewBinding Guide", "Modern Android view binding", "5 Sept 2025"),
            Materi("Kotlin Basics", "Introduction to Kotlin programming", "6 Sept 2025"),
            Materi("Material Design", "Implementing Material Design 3", "7 Sept 2025")
        )

        val adapter = MateriAdapter(materiList)
        recyclerView.adapter = adapter

        return view
    }
}