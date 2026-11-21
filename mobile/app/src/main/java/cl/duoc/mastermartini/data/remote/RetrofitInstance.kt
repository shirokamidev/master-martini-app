package cl.duoc.mastermartini.data.remote

import cl.duoc.mastermartini.BuildConfig
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    @Volatile
    var token: String? = null

    val api: ApiService by lazy {
        crear(BuildConfig.MARTINI_API_URL) { token }
    }

    val apiPublica: ApiService by lazy {
        crear(BuildConfig.MARTINI_API_URL) { null }
    }

    fun crear(baseUrl: String, obtenerToken: () -> String?): ApiService {
        require(baseUrl.startsWith("http://") || baseUrl.startsWith("https://"))
        val interceptor = Interceptor { cadena ->
            val solicitud = cadena.request().newBuilder()
            val tokenActual = obtenerToken()
            val ruta = cadena.request().url.encodedPath
            if (!tokenActual.isNullOrBlank() && ruta != "/api/v1/accesos/login" && ruta != "/api/v1/accesos/registro") {
                solicitud.header("Authorization", "Bearer $tokenActual")
            }
            try {
                val respuesta = cadena.proceed(solicitud.build())
                if (!respuesta.isSuccessful) {
                    MensajesServicio.registrar("HTTP ${respuesta.code} en ${cadena.request().method}")
                }
                respuesta
            } catch (error: java.io.IOException) {
                MensajesServicio.registrar("${cadena.request().method}: ${error.javaClass.simpleName}")
                throw error
            }
        }
        val cliente = OkHttpClient.Builder()
            .connectTimeout(10, java.util.concurrent.TimeUnit.SECONDS)
            .readTimeout(60, java.util.concurrent.TimeUnit.SECONDS)
            .writeTimeout(60, java.util.concurrent.TimeUnit.SECONDS)
            .addInterceptor(interceptor)
            .build()

        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(cliente)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
