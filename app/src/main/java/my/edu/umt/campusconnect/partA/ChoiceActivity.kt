
package my.edu.umt.campusconnect.partA

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.databinding.ActivityChoiceBinding

class ChoiceActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChoiceBinding

    companion object {
        const val EXTRA_CHOICE = "extra_choice"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityChoiceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnA.setOnClickListener {
            returnChoice("Option A")
        }

        binding.btnB.setOnClickListener {
            returnChoice("Option B")
        }
    }

    private fun returnChoice(choice: String) {

        val resultIntent = Intent().apply {
            putExtra(EXTRA_CHOICE, choice)
        }

        setResult(Activity.RESULT_OK, resultIntent)
        finish()
    }
}
