package campa.david.authfirebase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import campa.david.authfirebase.ui.theme.AuthFirebaseTheme
import campa.david.authfirebase.ui.theme.NavigationWrapper
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore

class MainActivity : ComponentActivity() {

    private lateinit var navHostontroller: NavHostController
    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        auth = Firebase.auth
        db = Firebase.firestore
        setContent {
            navHostontroller = rememberNavController()
            AuthFirebaseTheme {
                Surface (modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background){
                    NavigationWrapper(navHostontroller, auth)
                }

            }
        }
    }

    override fun onStart(){
        super.onStart()
        val currentUser  = auth.currentUser
        if(currentUser!=null){
        auth.signOut()
        }
    }

}

