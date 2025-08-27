package com.example.projectkkhm

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.projectkkhm.databinding.FragmentShoeBinding
import android.widget.TextView

class ShoeFragment : Fragment() {

    private lateinit var shoeAdapter: ShoeAdapter
    private lateinit var shoeCountText: TextView
    private var shoeList = mutableListOf<Shoe>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_shoe, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        shoeCountText = view.findViewById(R.id.shoeCountText)
        val recyclerView = view.findViewById<RecyclerView>(R.id.shoeRecyclerView)

        shoeAdapter = ShoeAdapter(shoeList)
        recyclerView.adapter = shoeAdapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // 테스트용 임시 데이터 추가
        addNewShoe("shoes1", R.drawable.shoes1)
        addNewShoe("shoes2", R.drawable.shoes2)
    }

    private fun addNewShoe(name: String, imageResId: Int) {
        shoeList.add(0, Shoe(name, imageResId)) // 최신이 위에 오게
        shoeAdapter.notifyDataSetChanged()
        shoeCountText.text = "총 신발 수: ${shoeList.size}"
    }
}