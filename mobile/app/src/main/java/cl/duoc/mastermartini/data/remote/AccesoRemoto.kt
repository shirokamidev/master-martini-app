package cl.duoc.mastermartini.data.remote


class AccesoRemoto(private val api: ApiService) {
    suspend fun iniciarSesion(correo: String, clave: String): SesionDTO? {
        val respuesta = api.entrar(LoginDTO(correo, clave))
        if (respuesta.code() == 401) {
            return null
        }
        if (!respuesta.isSuccessful) {
            throw ErrorServicio(respuesta.mensajeError("No se pudo iniciar sesión (${respuesta.code()})."))
        }
        return respuesta.body() ?: throw ErrorServicio("El servidor no devolvió la sesión.")
    }

    suspend fun registrar(correo: String, nombre: String, clave: String, rol: String): SesionDTO {
        val respuesta = api.registrar(RegistroDTO(correo, nombre, clave, rol))
        if (respuesta.code() == 409) {
            throw retrofit2.HttpException(respuesta)
        }
        if (!respuesta.isSuccessful) {
            throw ErrorServicio(respuesta.mensajeError("No se pudo registrar la cuenta (${respuesta.code()})."))
        }
        return respuesta.body() ?: throw ErrorServicio("El servidor no devolvió la sesión.")
    }
}
