package com.example.janaushadhi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.janaushadhi.navigation.AppNavigation
import com.example.janaushadhi.ui.theme.JanAushadhiTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            val themeViewModel: ThemeViewModel = viewModel()

            JanAushadhiTheme(

                darkTheme = themeViewModel.isDarkMode.value

            ) {

                AppNavigation(
                    themeViewModel = themeViewModel
                )

            }

        }

    }

}