package my.edu.umt.campusconnect

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import my.edu.umt.campusconnect.databinding.ActivityMainBinding
import my.edu.umt.campusconnect.partA.ExplicitSenderActivity
import my.edu.umt.campusconnect.partA.ImplicitActivity
import my.edu.umt.campusconnect.partA.ParcelSenderActivity
import my.edu.umt.campusconnect.partA.ResultApiActivity
import my.edu.umt.campusconnect.partA.FragmentLabActivity
import my.edu.umt.campusconnect.partA.BroadcastActivity
import my.edu.umt.campusconnect.partB.BoundServiceActivity
import my.edu.umt.campusconnect.partB.MessengerClientActivity
import my.edu.umt.campusconnect.partC.RetrofitActivity
import my.edu.umt.campusconnect.partC.WebSocketActivity
import my.edu.umt.campusconnect.partC.ShortRangeActivity

// Store information about each lab
data class Lab(
    val code: String,
    val title: String,
    val slide: String,
    val target: Class<*>
)

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // Lab list will be updated as we develop each task
    private val labs = listOf(
        Lab(
            "A1", "Explicit Intent", "5.2",
            ExplicitSenderActivity::class.java
        ),

        Lab(
            "A2", "Implicit Intent", "5.2",
            ImplicitActivity::class.java
        ),

        Lab(
            "A3",
            "Parcelable and Size Limit",
            "5.3",
            ParcelSenderActivity::class.java
        ),

        Lab(
            "A4",
            "Activity Result API",
            "5.4",
            ResultApiActivity::class.java
        ),

        Lab(
            "A5",
            "Fragments and ViewModel",
            "5.5",
            FragmentLabActivity::class.java
        ),

        Lab(
            "A6",
            "Broadcast",
            "5.6",
            BroadcastActivity::class.java
        ),

        Lab(
            "B1",
            "Bound Service",
            "5.8",
            BoundServiceActivity::class.java
        ),

        Lab(
            "B2",
            "Messenger IPC",
            "5.9",
            MessengerClientActivity::class.java
        ),

        Lab(
            "C1",
            "REST with Retrofit",
            "5.10",
            RetrofitActivity::class.java
        ),

        Lab(
            "C2",
            "WebSocket",
            "5.11",
            WebSocketActivity::class.java
        ),
        Lab("C3",
            "Short-Range Radios",
            "5.12-5.13",
            ShortRangeActivity::class.java
        ),
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "CampusConnect Labs"

        // Create a button for every lab
        labs.forEach { lab ->

            val button = MaterialButton(this).apply {

                text = "${lab.code} ${lab.title} (slide ${lab.slide})"

                isAllCaps = false

                setOnClickListener {
                    startActivity(
                        Intent(this@MainActivity, lab.target)
                    )
                }
            }

            binding.labList.addView(button)
        }
    }
}
