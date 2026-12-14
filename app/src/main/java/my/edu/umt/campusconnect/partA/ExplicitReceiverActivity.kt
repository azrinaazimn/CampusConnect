
package my.edu.umt.campusconnect.partA

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.databinding.ActivityExplicitReceiverBinding

class ExplicitReceiverActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NAME = "extra_name"
        const val EXTRA_YEAR = "extra_year"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val binding = ActivityExplicitReceiverBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "Explicit Intent Receiver"

        // Receive data from sender
        val name = intent.getStringExtra(EXTRA_NAME) ?: "(no name)"
        val year = intent.getIntExtra(EXTRA_YEAR, 0)

        // Display received information
        binding.tvGreeting.text = "Hello, $name (year $year)"

        // Close receiver and return to sender
        binding.btnClose.setOnClickListener {
            finish()
        }
    }
}
