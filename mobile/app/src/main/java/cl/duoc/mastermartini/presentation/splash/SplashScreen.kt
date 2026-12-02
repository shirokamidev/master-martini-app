package cl.duoc.mastermartini.presentation.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.R
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun SplashScreen() {
    Column(
        modifier = Modifier.fillMaxSize().background(CremaMarfil),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(R.drawable.martini_master),
            contentDescription = "Master Martini",
            modifier = Modifier.size(width = 220.dp, height = 160.dp),
            contentScale = ContentScale.Fit
        )
        Spacer(modifier = Modifier.height(26.dp))
        CircularProgressIndicator(color = VerdePino)
        Spacer(modifier = Modifier.height(12.dp))
        Text("Preparando Master Martini...", color = VerdePino)
    }
}
