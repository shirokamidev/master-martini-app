package cl.duoc.mastermartini.domain.model

object RolesCuenta {
    fun nombre(tipoCuenta: String): String = when (tipoCuenta) {
        "PERSONA" -> "Persona natural"
        "EMPRESA" -> "Empresa / Negocio"
        "CHEF_INTERNO" -> "Chef asesor"
        "MARKETING" -> "Marketing"
        "ADMIN" -> "Administrador"
        else -> "Invitado"
    }
}
