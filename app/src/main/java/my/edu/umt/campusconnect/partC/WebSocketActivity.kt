
package my.edu.umt.campusconnect.partC

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.databinding.ActivityWebSocketBinding
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener

class WebSocketActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWebSocketBinding

    private val client = OkHttpClient()

    private var socket: WebSocket? = null

    private val listener = object : WebSocketListener() {

        override fun onOpen(
            webSocket: WebSocket,
            response: Response
        ) {
            log("Connected")

            runOnUiThread {
                binding.tvStatus.text = "Status: connected"
            }
        }

        override fun onMessage(
            webSocket: WebSocket,
            text: String
        ) {
            log("Received: $text")
        }

        override fun onClosing(
            webSocket: WebSocket,
            code: Int,
            reason: String
        ) {
            webSocket.close(1000, null)
            log("Closing: $code")
        }

        override fun onClosed(
            webSocket: WebSocket,
            code: Int,
            reason: String
        ) {
            runOnUiThread {
                binding.tvStatus.text = "Status: closed"
            }
        }

        override fun onFailure(
            webSocket: WebSocket,
            t: Throwable,
            response: Response?
        ) {
            log("Failure: ${t.message}")

            runOnUiThread {
                binding.tvStatus.text = "Status: failed"
            }
        }
    }

    private fun log(line: String) {
        runOnUiThread {
            binding.tvLog.append("$line\n")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityWebSocketBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnConnect.setOnClickListener {

            if (socket != null) {
                log("Connection already started")
                return@setOnClickListener
            }

            val request = Request.Builder()
                .url("wss://ws.postman-echo.com/raw")
                .build()

            socket = client.newWebSocket(request, listener)

            binding.tvStatus.text = "Status: connecting..."
        }

        binding.btnSend.setOnClickListener {

            val text = binding.etMessage.text.toString().trim()

            if (text.isEmpty()) {
                binding.etMessage.error = "Enter a message"
                return@setOnClickListener
            }

            val ok = socket?.send(text) ?: false

            log(
                if (ok) "Sent: $text"
                else "Not connected"
            )
        }

        binding.btnDisconnect.setOnClickListener {

            val currentSocket = socket

            if (currentSocket != null) {
                currentSocket.close(1000, "bye")
                socket = null
            } else {
                log("No active connection")
            }
        }
    }

    override fun onStop() {
        socket?.close(1000, "screen hidden")
        socket = null

        client.dispatcher.cancelAll()

        super.onStop()
    }

    override fun onDestroy() {
        client.connectionPool.evictAll()
        client.dispatcher.executorService.shutdown()
        super.onDestroy()
    }
}
