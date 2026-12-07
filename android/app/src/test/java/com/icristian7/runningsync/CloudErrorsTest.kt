package com.icristian7.runningsync

import org.junit.Assert.*
import org.junit.Test

class CloudErrorsTest {
    @Test fun sslFailureIsNotReportedAsInvalidCredentialsOrUploadFailure() {
        val message = CloudErrors.message(526, "", CloudOperation.SIGN_IN)
        assertTrue(message.contains("certificado"))
        assertTrue(message.contains("iniciar sesión"))
        assertFalse(message.contains("sincronización"))
        assertFalse(message.contains("sin duplicar"))
        assertFalse(message.contains("contraseña incorrect"))
    }
    @Test fun signInRefreshAndUploadHaveDifferentRecoveryInstructions() {
        assertTrue(CloudErrors.message(503, "", CloudOperation.SIGN_IN).contains("iniciar sesión"))
        assertFalse(CloudErrors.message(503, "", CloudOperation.SIGN_IN).contains("duplicar"))
        assertTrue(CloudErrors.message(503, "", CloudOperation.UPLOAD).contains("sin duplicar"))
        assertTrue(CloudErrors.message(401, "", CloudOperation.REFRESH).contains("caducado"))
    }
    @Test fun knownAuthRejectionsAndProjectPauseAreDistinguished() {
        assertEquals("Correo o contraseña incorrectos.", CloudErrors.message(400, "invalid_credentials", CloudOperation.SIGN_IN))
        assertTrue(CloudErrors.message(400, "email_not_confirmed", CloudOperation.SIGN_IN).contains("Confirma tu correo"))
        assertTrue(CloudErrors.message(540, "", CloudOperation.SIGN_IN).contains("pausado"))
        assertTrue(CloudErrors.message(429, "", CloudOperation.SIGN_IN).contains("Espera"))
    }
}
