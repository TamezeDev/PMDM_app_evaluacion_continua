package com.zekiee.prdm_tamayo_ezequiel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.zekiee.prdm_tamayo_ezequiel.ui.navigate.AppNavigation
import com.zekiee.prdm_tamayo_ezequiel.ui.screens.VideoGamesMainScreen
import com.zekiee.prdm_tamayo_ezequiel.ui.theme.PRDM_Tamayo_EzequielTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PRDM_Tamayo_EzequielTheme {
                AppNavigation()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PRDM_Tamayo_EzequielTheme {
        AppNavigation()
    }
}