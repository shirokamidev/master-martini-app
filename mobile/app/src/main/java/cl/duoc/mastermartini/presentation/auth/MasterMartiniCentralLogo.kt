package cl.duoc.mastermartini.presentation.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.R


@Composable
fun MasterMartiniCentralLogo() {
    Image(
        painter = painterResource(id = R.drawable.martini_master),
        contentDescription = "Master Martini",
        modifier = Modifier.fillMaxWidth().height(120.dp).padding(horizontal = 12.dp),
        contentScale = ContentScale.Fit
    )
}
