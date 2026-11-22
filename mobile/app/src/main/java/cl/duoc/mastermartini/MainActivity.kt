package cl.duoc.mastermartini

import android.graphics.Color
import android.content.pm.PackageManager
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.mutableStateOf
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.VerdePino
import androidx.compose.material3.Text
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.design.atoms.BotonAccion
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.core.view.WindowCompat
import cl.duoc.mastermartini.ui.navigation.AppNavigation
import cl.duoc.mastermartini.ui.theme.MasterMartiniAppTheme


class MainActivity : ComponentActivity() {
    private val permisoRedLocal = "android.permission.ACCESS_LOCAL_NETWORK"
    private val redLocalPermitida = mutableStateOf(false)
    private val solicitudEnCurso = mutableStateOf(false)
    private val solicitarRedLocal = registerForActivityResult(ActivityResultContracts.RequestPermission()) { concedido ->
        redLocalPermitida.value = concedido
        solicitudEnCurso.value = false
    }

    private fun necesitaRedLocal(): Boolean {
        return Build.VERSION.SDK_INT >= 37 && BuildConfig.MARTINI_API_URL.startsWith("http://")
    }

    private fun comprobarRedLocal() {
        redLocalPermitida.value = !necesitaRedLocal() ||
            checkSelfPermission(permisoRedLocal) == PackageManager.PERMISSION_GRANTED
    }

    private fun pedirRedLocal() {
        solicitudEnCurso.value = true
        solicitarRedLocal.launch(permisoRedLocal)
    }

    override fun onResume() {
        super.onResume()
        comprobarRedLocal()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        cl.duoc.mastermartini.data.remote.MensajesServicio.iniciar(this)
        if (cl.duoc.mastermartini.data.remote.RetrofitInstance.token.isNullOrBlank()) {
            cl.duoc.mastermartini.data.remote.RetrofitInstance.token =
                cl.duoc.mastermartini.data.local.datastore.TokenSesion.recuperar(this)
        }
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.BLACK),
            navigationBarStyle = SystemBarStyle.dark(Color.BLACK)
        )
        window.decorView.setBackgroundColor(Color.BLACK)
        WindowCompat.getInsetsController(window, window.decorView).apply {
            isAppearanceLightStatusBars = false
            isAppearanceLightNavigationBars = false
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            window.isNavigationBarContrastEnforced = false
        }
        comprobarRedLocal()
        if (!redLocalPermitida.value) {
            pedirRedLocal()
        }
        setContent {
            MasterMartiniAppTheme {
                Box(modifier = Modifier.fillMaxSize().background(androidx.compose.ui.graphics.Color.Black)) {
                    if (redLocalPermitida.value) {
                        AppNavigation()
                    } else if (solicitudEnCurso.value) {
                        Box(modifier = Modifier.fillMaxSize().background(CremaMarfil))
                    } else {
                        Column(
                            modifier = Modifier.fillMaxSize().background(CremaMarfil)
                                .verticalScroll(rememberScrollState()).padding(24.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
                        ) {
                            Text("Acceso a la red local", color = VerdePino, style = MaterialTheme.typography.titleLarge)
                            Text("Android necesita este permiso para conectar con el servidor de Master Martini en tu red Wi-Fi.")
                            BotonAccion("Permitir acceso", onClick = { pedirRedLocal() })
                            BotonAccion("Abrir ajustes", onClick = {
                                startActivity(android.content.Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                                    android.net.Uri.parse("package:$packageName")))
                            })
                        }
                    }
                    Spacer(
                        modifier = Modifier.align(Alignment.TopCenter)
                            .fillMaxWidth()
                            .windowInsetsTopHeight(WindowInsets.statusBars)
                            .background(androidx.compose.ui.graphics.Color.Black)
                    )
                }
            }
        }
    }
}
