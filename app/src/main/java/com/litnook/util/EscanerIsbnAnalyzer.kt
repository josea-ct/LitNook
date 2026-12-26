package com.litnook.util

import android.annotation.SuppressLint
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.barcode.BarcodeScannerOptions
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.common.InputImage

class EscanerIsbnAnalyzer (
    private val cooldownMs: Long = 2_000L,
    private val onIsbnDetectado: (String) -> Unit,
    private val onError: (Throwable) -> Unit = {}
): ImageAnalysis.Analyzer {

    private val options = BarcodeScannerOptions.Builder()
        .setBarcodeFormats(
            Barcode.FORMAT_EAN_13,
            Barcode.FORMAT_EAN_8,
            Barcode.FORMAT_UPC_A,
            Barcode.FORMAT_UPC_E
        )
        .build()

    private val scanner = BarcodeScanning.getClient(options)

    @Volatile
    private var analisisPausado: Boolean = false

    private var ultimoIsbnEmitido: String? = null
    private var ultimaEmisionMs: Long = 0L

    /**
     * Pausa o reanuda la emisión de resultados.
     */
    fun establecerPausado(pausado: Boolean) {
        analisisPausado = pausado
    }

    /**
     * Reinicia el historial de *cooldown* para permitir reescanear el mismo libro inmediatamente.
     */

    fun reiniciarCooldown() {
        ultimoIsbnEmitido = null
        ultimaEmisionMs = 0L
    }

    /** Libera los recursos del cliente de ML Kit al destruir la pantalla o desvincular la cámara.*/
    fun cerrar() {
        scanner.close()
    }

    @SuppressLint("UnsafeOptInUsageError")
    override fun analyze(image: ImageProxy) {
        val mediaImage = image.image

        if (mediaImage == null || analisisPausado)  {
            image.close()
            return
        }

        val inputImage = InputImage.fromMediaImage(
            mediaImage,
            image.imageInfo.rotationDegrees
        )

        scanner.process(inputImage)
            .addOnSuccessListener { barcodes ->
                if (analisisPausado) return@addOnSuccessListener

                val isbnValido = barcodes
                    .firstNotNullOfOrNull { barcode  ->
                        IsbnUtils.normalizarIsbnLibro(barcode.rawValue)
                    }

                if (isbnValido != null && puedeEmitir(isbnValido)) {
                    ultimoIsbnEmitido = isbnValido
                    ultimaEmisionMs = System.currentTimeMillis()
                    onIsbnDetectado(isbnValido)
                }
            }
            .addOnFailureListener { e ->
                onError(e)
            }
            .addOnCompleteListener {
                image.close()
            }

    }

    private fun puedeEmitir(isbn: String): Boolean {
        val ahora = System.currentTimeMillis()

        return isbn != ultimoIsbnEmitido || (ahora - ultimaEmisionMs) >= cooldownMs
    }

}