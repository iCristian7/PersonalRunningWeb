package com.icristian7.runningsync

enum class CloudOperation(val description: String) {
    SIGN_IN("iniciar sesión"), REFRESH("renovar la sesión"), READ("consultar los entrenos"),
    UPLOAD("sincronizar los entrenos"), CHECK("comprobar la conexión")
}

object CloudErrors {
    fun message(status: Int, code: String, operation: CloudOperation): String {
        if (status == 525 || status == 526) return "El servicio de Supabase presenta un problema de certificado o conexión segura (HTTP $status). No es un rechazo de tu contraseña. Si persiste, revisa el estado del proyecto en Supabase y contacta con su soporte. No se puede ${operation.description} hasta que el servicio responda correctamente."
        if (status == 540) return "El proyecto de Supabase está pausado (HTTP 540). Abre su panel y reanúdalo antes de ${operation.description}."
        if (status == 429) return "Demasiados intentos. Espera unos minutos antes de ${operation.description} de nuevo (HTTP 429)."
        if (code == "PGRST204") return "Falta actualizar la tabla de Supabase. Ejecuta la migración 202610190001_workout_details.sql antes de sincronizar con esta versión."
        if (operation == CloudOperation.SIGN_IN && status in listOf(400, 401, 422)) return when (code) {
            "invalid_credentials" -> "Correo o contraseña incorrectos."
            "email_not_confirmed" -> "Confirma tu correo antes de iniciar sesión."
            else -> "No se pudo iniciar sesión. Revisa el correo, la contraseña y la confirmación de la cuenta (HTTP $status)."
        }
        if (operation == CloudOperation.REFRESH && status in listOf(400, 401, 422)) return "La sesión ha caducado o ya no es válida. Vuelve a entrar con tu cuenta."
        return when (status) {
            400, 401 -> "No se pudo ${operation.description} con la sesión actual. Vuelve a entrar (HTTP $status)."
            403 -> "Acceso denegado. Comprueba los permisos de tu cuenta (HTTP 403)."
            404 -> if (operation == CloudOperation.READ || operation == CloudOperation.UPLOAD)
                "No se encuentra la tabla de entrenos. Comprueba la configuración de Supabase (HTTP 404)."
                else "No se encuentra el servicio de acceso. Revisa la configuración de Supabase (HTTP 404)."
            else -> "El servidor no pudo ${operation.description} (HTTP $status)." +
                if (operation == CloudOperation.UPLOAD) " Puedes reintentar sin duplicar entrenos." else " Vuelve a intentarlo más tarde."
        }
    }
}
