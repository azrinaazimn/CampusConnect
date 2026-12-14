
package my.edu.umt.campusconnect.partB

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.IBinder
import android.os.Process
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.databinding.ActivityBoundServiceBinding

class BoundServiceActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBoundServiceBinding

    private var service: CounterService? = null
    private var bound = false

    // Connect Activity to Service
    private val connection = object : ServiceConnection {

        override fun onServiceConnected(
            name: ComponentName,
            binder: IBinder
        ) {

            service =
                (binder as CounterService.LocalBinder).getService()

            bound = true

            binding.tvStatus.text =
                "Connected!\nService PID: ${service?.pid()}\nMy PID: ${Process.myPid()}"
        }

        override fun onServiceDisconnected(name: ComponentName) {

            service = null
            bound = false

            binding.tvStatus.text = "Disconnected"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityBoundServiceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Request next number from Service
        binding.btnNext.setOnClickListener {

            val s = service

            if (s != null) {
                binding.tvNumber.text =
                    "Number: ${s.nextNumber()}"
            } else {
                Toast.makeText(
                    this,
                    "Not bound yet",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // Start the Service independently
        binding.btnStart.setOnClickListener {

            startService(
                Intent(this, CounterService::class.java)
            )

            Toast.makeText(
                this,
                "Service started",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Stop the started Service
        binding.btnStop.setOnClickListener {

            stopService(
                Intent(this, CounterService::class.java)
            )

            Toast.makeText(
                this,
                "Stop service requested",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Measure 1000 local Service calls
        binding.btnLoop.setOnClickListener {

            val s = service ?: return@setOnClickListener

            val t0 = System.nanoTime()

            repeat(1000) {
                s.nextNumber()
            }

            val elapsed = (System.nanoTime() - t0) / 1000

            binding.tvNumber.text =
                "1000 local calls: $elapsed microseconds"
        }
    }

    // Connect when Activity becomes visible
    override fun onStart() {
        super.onStart()

        bindService(
            Intent(this, CounterService::class.java),
            connection,
            Context.BIND_AUTO_CREATE
        )
    }

    // Disconnect when Activity is no longer visible
    override fun onStop() {
        if (bound) {
            unbindService(connection)
            bound = false
            service = null
        }

        super.onStop()
    }
}
