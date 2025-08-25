import android.content.Context
import androidx.navigation.NavController
import com.example.canciones.InicioDeSesion.RegisterRequest
import com.example.canciones.InicioDeSesion.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


suspend fun registro(
    username: String,
    password: String,
    context: Context,
    navController: NavController,
    onResult: (String) -> Unit
) {
    try {
        val registerRequest = RegisterRequest(username, password)

        // Llamada a la API en un hilo de IO
        val response = withContext(Dispatchers.IO) {
            RetrofitClient.apiService.createUsers(registerRequest)
        }

        if (response.isSuccessful) {
            // Si la respuesta es exitosa
            saveUsername(context, username) // Guardar el nombre de usuario localmente
            navController.navigate("Portada")
        } else {
            // Si hay un error en la respuesta
            onResult("❌ Error en el registro")
        }
    } catch (e: Exception) {
        // Si ocurre un error de red u otro tipo de error
        onResult("⚠️ Error: ${e.message}")
    }
}
