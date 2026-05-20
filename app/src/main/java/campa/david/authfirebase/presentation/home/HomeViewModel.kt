package campa.david.authfirebase.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import campa.david.authfirebase.presentation.model.Artist
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

class HomeViewModel : ViewModel() {

    private val db: FirebaseFirestore = Firebase.firestore

    private val _artist = MutableStateFlow<List<Artist>>(emptyList())
    val artist: StateFlow<List<Artist>> = _artist

    init {
//        repeat(20){
//            loadData()
//        }

       getArtists()
    }

    private fun loadData(){
        val random = (1..1000).random()
        val artist = Artist(name = "Random $random", description = "Description random numero $random", image = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQloFBXdJpz-BwRdlA2tRGZabgoHaMMy3DAyRilDT0FRgQ7YymDiws_mQl0bv4LBMWjSnmMZErUS_Efaqug6UobclXP3pvUgkiliBV7PH9v&s=10")

        db.collection("artists").add(artist)
    }

    private fun getArtists() {
        viewModelScope.launch {
            val result:List<Artist> = withContext(Dispatchers.IO){
                getAllArtists()
            }
            _artist.value = result
        }
    }

    suspend fun getAllArtists(): List<Artist> {
        return try{

        db.collection("artists")
            .get()
            .await()
            .documents
            .mapNotNull { snapshot ->
                snapshot.toObject(Artist::class.java)

            }
        } catch (e: Exception){
            emptyList<Artist>()
        }

    }


}