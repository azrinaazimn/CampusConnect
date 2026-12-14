package my.edu.umt.campusconnect.partA

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.databinding.ActivityStudentDetailBinding

class StudentDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStudentDetailBinding

    companion object {
        const val EXTRA_STUDENT = "extra_student"
        const val EXTRA_ID = "extra_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityStudentDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        @Suppress("DEPRECATION")
        val student = intent.getParcelableExtra<Student>(EXTRA_STUDENT)
            ?: StudentRepository.find(
                intent.getIntExtra(EXTRA_ID, -1)
            )

        binding.tvDetail.text = student?.let {
            "Student Details\n\n" +
                    "Name: ${it.name}\n" +
                    "Matric: ${it.matric}\n" +
                    "CGPA: ${it.cgpa}"
        } ?: "Student not found"
    }
}
