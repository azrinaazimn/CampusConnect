
package my.edu.umt.campusconnect.partB

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.Message
import android.os.Messenger
import android.os.Process
import android.os.RemoteException
import android.os.SystemClock
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.bundleOf
import my.edu.umt.campusconnect.databinding.ActivityMessengerClientBinding

class MessengerClientActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMessengerClientBinding

    private var serviceMessenger: Messenger? = null
    private var bound = false

    private var pending = 0
    private var t0 = 0L

    private val clientMessenger = Messenger(
        object : Handler(Looper.getMainLooper()) {

            override fun handleMessage(msg: Message) {

                if (msg.what != MessengerService.MSG_REPLY) return

                if (pending > 0) {

                    if (--pending == 0) {

                        val elapsed =
                            SystemClock.elapsedRealtime() - t0

                        binding.tvReply.text =
                            "1000 round trips: $elapsed ms"
                    }

                } else {

                    val replyText =
                        msg.data.getString(MessengerService.KEY_TEXT)

                    val servicePid =
                        msg.data.getInt(MessengerService.KEY_PID)

                    binding.tvReply.text =
                        "$replyText\n\n" +
                                "Service PID: $servicePid\n" +
                                "My PID: ${Process.myPid()}"
                }
            }
        }
    )

    private val connection = object : ServiceConnection {

        override fun onServiceConnected(
            name: ComponentName,
            binder: IBinder
        ) {

            serviceMessenger = Messenger(binder)
            bound = true

            Log.d(
                "LAB",
                "binder class = ${binder.javaClass.name}"
            )

            binding.tvStatus.text = "Connected to Messenger Service"
        }

        override fun onServiceDisconnected(name: ComponentName) {

            serviceMessenger = null
            bound = false

            binding.tvStatus.text = "Disconnected"
        }
    }

    private fun send(text: String) {

        val msg = Message.obtain(
            null,
            MessengerService.MSG_HELLO
        ).apply {

            data = bundleOf(
                MessengerService.KEY_TEXT to text
            )

            replyTo = clientMessenger
        }

        try {

            serviceMessenger?.send(msg)

        } catch (e: RemoteException) {

            binding.tvStatus.text = "Send failed"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMessengerClientBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSend.setOnClickListener {

            val message = binding.etText.text.toString().trim()

            if (message.isNotEmpty()) {
                send(message)
            } else {
                binding.etText.error = "Please enter a message"
            }
        }

        binding.btnBench.setOnClickListener {

            if (!bound) {
                binding.tvStatus.text = "Service is not connected"
                return@setOnClickListener
            }

            pending = 1000
            t0 = SystemClock.elapsedRealtime()

            repeat(1000) { index ->
                send("ping $index")
            }
        }
    }

    override fun onStart() {
        super.onStart()

        bindService(
            Intent(this, MessengerService::class.java),
            connection,
            Context.BIND_AUTO_CREATE
        )
    }

    override fun onStop() {
        if (bound) {
            unbindService(connection)
            bound = false
            serviceMessenger = null
        }

        super.onStop()
    }
}
