package com.manekelsa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import com.manekelsa.navigation.ManeKelsaNavGraph
import com.manekelsa.ui.theme.ManeKelsaTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ManeKelsaTheme {
                Surface {
                    ManeKelsaNavGraph()
                }
            }
        }
    }
}
