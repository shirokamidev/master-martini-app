package cl.duoc.mastermartini.data.remote

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ArchivoRemotoTest {
    @Test
    fun identificaVideosPorExtension() {
        assertEquals("video/mp4", ArchivoRemoto.tipoPorExtension("MP4"))
        assertEquals("video/quicktime", ArchivoRemoto.tipoPorExtension("mov"))
        assertEquals("video/x-matroska", ArchivoRemoto.tipoPorExtension("mkv"))
        assertEquals("video/webm", ArchivoRemoto.tipoPorExtension("webm"))
    }
}
