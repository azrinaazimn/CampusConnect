
package my.edu.umt.campusconnect.partA

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SharedViewModel : ViewModel() {

    // Private counter value
    private val _count = MutableLiveData(0)

    // Public counter value
    val count: LiveData<Int> = _count

    // Increase counter
    fun increment() {
        _count.value = (_count.value ?: 0) + 1
    }
}
