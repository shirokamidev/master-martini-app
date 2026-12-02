package cl.duoc.mastermartini.data.remote

import java.io.IOException

class ErrorServicio(val mensajeUsuario: String) : IOException(mensajeUsuario)
