package cl.duoc.mastermartini.data.remote

import com.google.gson.JsonObject
import okhttp3.MultipartBody
import retrofit2.http.Multipart
import retrofit2.http.Part
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {
    @POST("api/v1/consultas/seguimiento")
    suspend fun consultarCodigo(@Body datos: CodigoConsultaDTO): Response<SeguimientoConsultaDTO>

    @Multipart
    @POST("api/v1/archivos")
    suspend fun subirArchivo(@Part archivo: MultipartBody.Part): Response<ArchivoDTO>

    @GET("api/v1/perfiles/empresas")
    suspend fun listarEmpresasPublicas(): Response<List<JsonObject>>

    @GET("api/v1/{recurso}")
    suspend fun listar(@Path("recurso") recurso: String): Response<List<JsonObject>>

    @GET("api/v1/{recurso}/{id}")
    suspend fun obtener(@Path("recurso") recurso: String, @Path("id") id: String): Response<JsonObject>

    @POST("api/v1/{recurso}")
    suspend fun crear(@Path("recurso") recurso: String, @Body datos: JsonObject): Response<JsonObject>

    @PUT("api/v1/{recurso}/{id}")
    suspend fun actualizar(@Path("recurso") recurso: String, @Path("id") id: String, @Body datos: JsonObject): Response<JsonObject>

    @DELETE("api/v1/{recurso}/{id}")
    suspend fun eliminar(@Path("recurso") recurso: String, @Path("id") id: String): Response<Unit>

    @POST("api/v1/accesos/desactivacion")
    suspend fun desactivarCuenta(@Body datos: JsonObject): Response<Unit>

    @POST("api/v1/accesos/login")
    suspend fun entrar(@Body datos: LoginDTO): Response<SesionDTO>

    @POST("api/v1/accesos/registro")
    suspend fun registrar(@Body datos: RegistroDTO): Response<SesionDTO>
}
