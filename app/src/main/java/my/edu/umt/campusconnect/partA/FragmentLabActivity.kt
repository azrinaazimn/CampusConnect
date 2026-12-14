
package my.edu.umt.campusconnect.partA

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.R
import my.edu.umt.campusconnect.databinding.ActivityFragmentLabBinding

class FragmentLabActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFragmentLabBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityFragmentLabBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Add Header Fragment only once
        if (savedInstanceState == null) {

            supportFragmentManager.beginTransaction()
                .replace(
                    R.id.fcvHeader,
                    HeaderFragment.newInstance("Fragment Communication Lab")
                )
                .commit()
        }
    }
}
