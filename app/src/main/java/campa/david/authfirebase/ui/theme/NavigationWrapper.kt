package campa.david.authfirebase.ui.theme

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import campa.david.authfirebase.presentation.home.HomeScreen
import campa.david.authfirebase.presentation.initial.InitialScreen
import campa.david.authfirebase.presentation.login.LoginScreen
import campa.david.authfirebase.presentation.signup.SignUpScreen
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun NavigationWrapper(
    navHostController: NavHostController,
    auth: FirebaseAuth
){
    NavHost(navController = navHostController, startDestination = "initial"){
        composable("initial"){
            InitialScreen(
                navigateToLogin = {navHostController.navigate("logIn")},
                navigateToSignUp = {navHostController.navigate("signUp")}
            )
        }
        composable("logIn"){
            LoginScreen(auth){ navHostController.navigate("home") }
        }
        composable("signUp"){
            SignUpScreen(auth)
        }
        composable ("home"){
            HomeScreen()
        }

    }
}