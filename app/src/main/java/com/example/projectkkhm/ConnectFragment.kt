package com.example.projectkkhm

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.projectkkhm.databinding.FragmentConnectBinding

class ConnectFragment : Fragment() {

    private var _binding: FragmentConnectBinding? = null
    private val binding get() = _binding!!

    private lateinit var mqtt: MQTTManager
    private var btServer: BluetoothPhotoServerOld? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentConnectBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // MQTTManager는 생성 시 connect() 하도록 구현되어 있음
        mqtt = MQTTManager(requireContext())

        binding.btnMqttConnect.setOnClickListener {
            binding.txtStatus.text = "MQTT: 연결 시도(자동 연결)"
        }

        binding.btnMqttPublish.setOnClickListener {
            mqtt.publish("hello from ConnectFragment")
            binding.txtStatus.text = "MQTT: 메시지 발행 완료"
        }

        binding.btnBtStart.setOnClickListener {
            if (btServer == null) {
                btServer = BluetoothPhotoServerOld(
                    requireContext(),
                    onSaved = { path ->
                        binding.txtStatus.text = "BT 저장 완료: $path"
                    },
                    onError = { e ->
                        binding.txtStatus.text = "BT 에러: ${e.message}"
                    }
                )
            }
            btServer?.start()
            binding.txtStatus.text = "BT: 수신 대기 시작"
        }

        binding.btnBtStop.setOnClickListener {
            btServer?.stop()
            binding.txtStatus.text = "BT: 수신 중지"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        btServer?.stop()
        _binding = null
    }
}