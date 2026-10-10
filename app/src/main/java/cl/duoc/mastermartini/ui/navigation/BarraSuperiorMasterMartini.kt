package cl.duoc.mastermartini.ui.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.R
import cl.duoc.mastermartini.ui.design.atoms.IconButton
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.ErrorRojo
import cl.duoc.mastermartini.ui.theme.TextoPrincipal


@Composable
fun BarraSuperiorMasterMartini(
    onSearchClick: () -> Unit = {},
    onScannerClick: () -> Unit = {},
    onMapClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    hayNotificacionesNuevas: Boolean = false,
    onFavoritosClick: () -> Unit = {},
    onInicioClick: () -> Unit = {},
    onCerrarSesion: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    mostrarAcciones: Boolean = true
) {
    Surface(
        color = CremaMarfil,
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .padding(horizontal = if (onCerrarSesion == null) 16.dp else 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Box(modifier = Modifier.clickable(onClick = onInicioClick)) {
                MasterMartiniHeaderLogo(compact = onCerrarSesion != null)
            }

            if (mostrarAcciones) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(1.dp)
                ) {

                    IconButton(
                        onClick = onSearchClick,
                        modifier = Modifier.size(44.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Buscar",
                            tint = TextoPrincipal,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    IconButton(
                        onClick = onMapClick,
                        modifier = Modifier.size(44.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Map,
                            contentDescription = "Ver mapa de puntos de venta",
                            tint = TextoPrincipal,
                            modifier = Modifier.size(23.dp)
                        )
                    }

                    IconButton(
                        onClick = onScannerClick,
                        modifier = Modifier.size(44.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.QrCodeScanner,
                            contentDescription = "Escanear producto",
                            tint = TextoPrincipal,
                            modifier = Modifier.size(23.dp)
                        )
                    }

                    IconButton(
                        onClick = onFavoritosClick,
                        modifier = Modifier.size(44.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.FavoriteBorder,
                            contentDescription = "Mis favoritos",
                            tint = TextoPrincipal,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    Box(
                        modifier = Modifier.size(44.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        IconButton(
                            onClick = onNotificationsClick,
                            modifier = Modifier.size(44.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Notifications,
                                contentDescription = "Notificaciones",
                                tint = TextoPrincipal,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        if (hayNotificacionesNuevas) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .align(Alignment.TopEnd)
                                    .offset(x = (-8).dp, y = 8.dp)
                                    .clip(CircleShape)
                                    .background(DoradoCaramelo)
                                    .border(1.dp, CremaMarfil, CircleShape)
                            )
                        }
                    }
                    if (onCerrarSesion != null) {
                        IconButton(
                            onClick = onCerrarSesion,
                            modifier = Modifier.size(44.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                                contentDescription = "Cerrar sesión",
                                tint = ErrorRojo,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }

                }
            }
        }
    }
}

@Composable
fun MasterMartiniHeaderLogo(compact: Boolean = false) {
    Image(
        painter = painterResource(R.drawable.martini_master),
        contentDescription = "Master Martini",
        modifier = Modifier.size(width = if (compact) 66.dp else 82.dp, height = 44.dp),
        contentScale = ContentScale.Fit
    )
}
