
package my.edu.umt.campusconnect.partA

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.databinding.ActivityResultApiBinding

class ResultApiActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultApiBinding

    // 1. Get image from gallery
    private val pickImage =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->

            if (uri != null) {
                binding.imgPreview.setImageURI(uri)
                binding.tvInfo.text = "Picked: $uri"
            } else {
                binding.tvInfo.text = "No image chosen"
            }
        }

    // 2. Take picture preview
    private val takePicture =
        registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap: Bitmap? ->

            if (bitmap != null) {
                binding.imgPreview.setImageBitmap(bitmap)
                binding.tvInfo.text = "Photo captured successfully"
            } else {
                binding.tvInfo.text = "No photo taken"
            }
        }

    // 3. Receive result from ChoiceActivity
    private val chooseOption =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->

            if (result.resultCode == Activity.RESULT_OK) {

                val choice = result.data?.getStringExtra(
                    ChoiceActivity.EXTRA_CHOICE
                )

                binding.tvInfo.text = "Selected: $choice"

            } else {
                binding.tvInfo.text = "Selection cancelled"
            }
        }

    // 4. Request location permission
    private val requestLocation =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->

            if (granted) {
                binding.tvInfo.text = "Location permission granted"
            } else {
                binding.tvInfo.text = "Location permission denied"
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityResultApiBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Open gallery
        binding.btnPick.setOnClickListener {
            pickImage.launch("image/*")
        }

        // Open camera
        binding.btnPhoto.setOnClickListener {
            takePicture.launch(null)
        }

        // Open ChoiceActivity
        binding.btnAsk.setOnClickListener {

            val intent = Intent(
                this,
                ChoiceActivity::class.java
            )

            chooseOption.launch(intent)
        }

        // Request location permission
        binding.btnPermission.setOnClickListener {
            requestLocation.launch(
                Manifest.permission.ACCESS_COARSE_LOCATION
            )
        }
    }
}
