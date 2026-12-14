
package my.edu.umt.campusconnect.partA

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import my.edu.umt.campusconnect.databinding.ActivityBroadcastBinding

class BroadcastActivity : AppCompatActivity() {

    companion object {
        const val ACTION_PING =
            "my.edu.umt.campusconnect.LAB_PING"
    }

    private lateinit var binding: ActivityBroadcastBinding
    private var pingCount = 0

    // Receiver 1: receives Airplane Mode changes from Android
    private val airplaneReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {

            val on = intent.getBooleanExtra("state", false)

            val msg = if (on) {
                "Airplane mode ON"
            } else {
                "Airplane mode OFF"
            }

            Toast.makeText(
                context,
                msg,
                Toast.LENGTH_SHORT
            ).show()

            binding.tvAirplane.text = msg
        }
    }

    // Receiver 2: receives our custom broadcast
    private val pingReceiverA = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {

            val number = intent.getIntExtra("n", 0)

            binding.tvPing.text =
                "Receiver A got ping #$number"
        }
    }

    // Receiver 3: also receives the same custom broadcast
    private val pingReceiverB = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {

            val number = intent.getIntExtra("n", 0)

            Log.d("LAB", "Receiver B also got ping #$number")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityBroadcastBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Send a custom broadcast when button is clicked
        binding.btnPing.setOnClickListener {

            val ping = Intent(ACTION_PING)
                .setPackage(packageName)
                .putExtra("n", ++pingCount)

            sendBroadcast(ping)
        }
    }

    // Register receivers when Activity becomes visible
    override fun onStart() {
        super.onStart()

        val flag = ContextCompat.RECEIVER_NOT_EXPORTED

        ContextCompat.registerReceiver(
            this,
            airplaneReceiver,
            IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED),
            flag
        )

        ContextCompat.registerReceiver(
            this,
            pingReceiverA,
            IntentFilter(ACTION_PING),
            flag
        )

        ContextCompat.registerReceiver(
            this,
            pingReceiverB,
            IntentFilter(ACTION_PING),
            flag
        )
    }

    // Unregister receivers when Activity is no longer visible
    override fun onStop() {
        super.onStop()

        unregisterReceiver(airplaneReceiver)
        unregisterReceiver(pingReceiverA)
        unregisterReceiver(pingReceiverB)
    }
}
