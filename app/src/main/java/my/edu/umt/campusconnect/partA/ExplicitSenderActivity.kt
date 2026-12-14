package my.edu.umt.campusconnect.partA

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.databinding.ActivityExplicitSenderBinding
import kotlin.jvm.java

class ExplicitSenderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityExplicitSenderBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityExplicitSenderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "Explicit Intent Sender"

        binding.btnSend.setOnClickListener {

            // Create an explicit Intent
            val intent = Intent(
                this,
                ExplicitReceiverActivity::class.java
            )

            // Create a Bundle to store data
            val extras = Bundle().apply {
                putString(
                    ExplicitReceiverActivity.EXTRA_NAME,
                    binding.etName.text.toString()
                )

                putInt(
                    ExplicitReceiverActivity.EXTRA_YEAR,
                    2
                )
            }

// Attach Bundle to Intent
            intent.putExtras(extras)

            // Open receiver Activity
            startActivity(intent)
        }
    }
}
