
package my.edu.umt.campusconnect.partA

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import my.edu.umt.campusconnect.R

class DisplayFragment : Fragment(R.layout.fragment_display) {

    private val shared: SharedViewModel by activityViewModels()

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        val tvNote = view.findViewById<TextView>(R.id.tvNote)
        val tvCount = view.findViewById<TextView>(R.id.tvCount)

        // Receive note from InputFragment
        parentFragmentManager.setFragmentResultListener(
            InputFragment.NOTE_REQUEST,
            viewLifecycleOwner
        ) { _, bundle ->

            tvNote.text = "Note: ${bundle.getString("note")}"
        }

        // Observe shared counter
        shared.count.observe(viewLifecycleOwner) { count ->

            tvCount.text = "Count: $count"
        }
    }
}
