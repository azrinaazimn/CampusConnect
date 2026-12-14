
package my.edu.umt.campusconnect.partA

import android.content.Intent
import android.os.Bundle
import android.os.Parcel
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.databinding.ActivityParcelSenderBinding

class ParcelSenderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityParcelSenderBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityParcelSenderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Send Parcelable Student Object
        binding.btnParcel.setOnClickListener {
            val student = Student("Aina", "S12345", 3.65)

            val intent = Intent(this, StudentDetailActivity::class.java)
            intent.putExtra(StudentDetailActivity.EXTRA_STUDENT, student)

            startActivity(intent)
        }

        // Send Student ID only
        binding.btnId.setOnClickListener {
            val intent = Intent(this, StudentDetailActivity::class.java)
            intent.putExtra(StudentDetailActivity.EXTRA_ID, 2)

            startActivity(intent)
        }

        // Benchmark Parcelable vs Serializable
        binding.btnBench.setOnClickListener {
            binding.tvResult.text = benchmark()
        }

        // Test large data transfer
        binding.btnTooBig.setOnClickListener {
            val intent = Intent(this, StudentDetailActivity::class.java)

            intent.putExtra("blob", ByteArray(2 * 1024 * 1024))

            startActivity(intent)
        }
    }

    private fun benchmark(): String {

        val student = Student("Aina", "S12345", 3.65)
        val serialStudent = StudentS("Aina", "S12345", 3.65)

        fun timeMs(write: (Parcel) -> Unit): Long {
            val start = System.nanoTime()

            repeat(5000) {
                val parcel = Parcel.obtain()
                write(parcel)
                parcel.recycle()
            }

            return (System.nanoTime() - start) / 1_000_000
        }

        timeMs { it.writeParcelable(student, 0) }
        timeMs { it.writeSerializable(serialStudent) }

        val parcelTime = timeMs { it.writeParcelable(student, 0) }
        val serialTime = timeMs { it.writeSerializable(serialStudent) }

        return "Parcelable: $parcelTime ms\n" +
                "Serializable: $serialTime ms\n" +
                "(5000 writes)"
    }
}
