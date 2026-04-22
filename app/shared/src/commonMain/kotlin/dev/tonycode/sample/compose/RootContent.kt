package dev.tonycode.sample.compose

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import dev.tonycode.sample.core.designsystem.theme.DsTheme
import dev.tonycode.sample.core.designsystem.theme.NavigationBarColorEffect
import dev.tonycode.sample.core.platform.presentation.platformName

@Composable
@Preview
fun RootContent() {
    DsTheme {
        NavigationBarColorEffect()

        Scaffold { innerPadding ->
            Box(Modifier.padding(innerPadding).fillMaxSize()) {
                Text(
                    text = "Hello, $platformName!",
                    modifier = Modifier.align(Alignment.Center),
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
