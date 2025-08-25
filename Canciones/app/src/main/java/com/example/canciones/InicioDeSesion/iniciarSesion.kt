import android.content.Context
import androidx.navigation.NavHostController
import com.example.canciones.InicioDeSesion.LoginRequest
import com.example.canciones.InicioDeSesion.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext



suspend fun iniciarSesion(
    username: String,
    password: String,
    context: Context,
    navController: NavHostController,
    onResult: (String) -> Unit
) {
    try {
        val loginRequest = LoginRequest(username, password)

        val response = withContext(Dispatchers.IO) {
            RetrofitClient.apiService.login(loginRequest)
        }
        val body = response.message

        saveUsername(context, username)

        navController.navigate("Portada") {
            popUpTo("Login") { inclusive = true }
        }
    } catch (e: Exception) {
        // Si ocurre un error, lo mostramos
        onResult("Error: ${e.message}")
    }
}




fun saveUsername(context: Context, username: String) {
    val sharedPreferences = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
    val editor = sharedPreferences.edit()
    editor.putString("username", username)
    editor.apply()
}

fun getUsername(context: Context): String? {
    val sharedPreferences = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
    return sharedPreferences.getString("username", null)
}