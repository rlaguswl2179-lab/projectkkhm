package com.example.projectkkhm

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment

class StartFragment : Fragment() {

    private lateinit var mqttManager: MQTTManager

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_start, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        mqttManager = MQTTManager(requireContext())

        val startButton: Button = view.findViewById(R.id.btn_start)
        startButton.setOnClickListener {
            mqttManager.publish("start")  // 👈 여기서 MQTT 메시지 전송-BTN_START 공부해보기
        }
    }
}