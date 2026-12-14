
package my.edu.umt.campusconnect.partA

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import my.edu.umt.campusconnect.R

class InputFragment : Fragment(R.layout.fragment_input) {

    companion object {
        const val NOTE_REQUEST = "note_request"
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        val et = view.findViewById<EditText>(R.id.etNote)
        val btnSend = view.findViewById<Button>(R.id.btnSendNote)

        btnSend.setOnClickListener {

            val note = et.text.toString()

            parentFragmentManager.setFragmentResult(
                NOTE_REQUEST,
                bundleOf("note" to note)
            )

            et.text.clear()
        }
    }
}
