package com.example.projectkkhm

import android.content.Context
import android.util.Log
import info.mqtt.android.service.MqttAndroidClient   // ← 이거
import org.eclipse.paho.client.mqttv3.*               // OK

class MQTTManager(context: Context) {
    private val serverUri = "tcp://broker.hivemq.com:1883"
    private val clientId = "AndroidClient_" + System.currentTimeMillis()
    private val topic = "shoe/start"

    private var mqttClient: MqttAndroidClient =
        MqttAndroidClient(context, serverUri, clientId)

    init {
        connect()
    }

    private fun connect() {
        Log.d("MQTT", "📡 MQTTManager 생성됨!")

        val options = MqttConnectOptions().apply {
            isAutomaticReconnect = true
            isCleanSession = true
        }

        mqttClient.connect(options, null, object : IMqttActionListener {
            override fun onSuccess(asyncActionToken: IMqttToken?) {
                Log.d("MQTT", "✅ 연결 성공!")
            }

            override fun onFailure(asyncActionToken: IMqttToken?, exception: Throwable?) {
                Log.e("MQTT", "❌ 연결 실패: ${exception?.message}")
            }
        })
    }

    fun publish(message: String) {
        try {
            val mqttMessage = MqttMessage()
            mqttMessage.payload = message.toByteArray()
            mqttClient.publish(topic, mqttMessage)
            Log.d("MQTT", "📤 메시지 전송됨: $message")
        } catch (e: Exception) {
            Log.e("MQTT", "🚫 메시지 전송 실패: ${e.message}")
        }
    }
}