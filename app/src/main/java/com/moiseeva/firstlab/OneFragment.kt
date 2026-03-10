package com.moiseeva.firstlab

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.*

class OneFragment : Fragment() {

    private val myAdapter = PhonesAdapter()
    private var isAscending = true

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(R.layout.fragment_one, container, false)

        val recyclerView = root.findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = myAdapter

        val btnSort = root.findViewById<Button>(R.id.btnSort)

        myAdapter.setupPhones(PhonesData.phonesArr)

        btnSort.setOnClickListener {


            if (isAscending) {
                btnSort.text = "По цене: сначала дешевле"
            } else {
                btnSort.text = "По цене: сначала дороже"
            }

            isAscending = !isAscending

            myAdapter.setupPhones(PhonesData.phonesArr, true, isAscending)
        }
        return root
    }
}