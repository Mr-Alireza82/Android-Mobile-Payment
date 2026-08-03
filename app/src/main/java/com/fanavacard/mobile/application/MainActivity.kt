package com.fanavacard.mobile.application

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import androidx.navigation.compose.rememberNavController
import com.fanavacard.mobile.application.navigation.AppNavigator
import com.fanavacard.mobile.application.startup.application.model.StartupTracker
import com.fanavacard.mobile.application.startup.presenation.model.valueObject.StartupState
import com.fanavacard.mobile.application.startup.presenation.viewmodel.ActivityStartupViewModel
import com.fanavacard.mobile.core.ui.theme.MobileFanavacardTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val startupViewModel: ActivityStartupViewModel by viewModels()

    @Inject
    lateinit var startupTracker: StartupTracker

    override fun onCreate(savedInstanceState: Bundle?) {

        val splashScreen = installSplashScreen()

        splashScreen.setKeepOnScreenCondition {
            !startupTracker.applicationReady.value ||
                    startupViewModel.state.value is StartupState.Loading
        }

        super.onCreate(savedInstanceState)

        WindowCompat.setDecorFitsSystemWindows(window, false)
        enableEdgeToEdge()

        setContent {

            MobileFanavacardTheme(dynamicColor = false) {

                val navController = rememberNavController()

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { padding ->

                    AppNavigator(
                        navController = navController,
                        modifier = Modifier.padding(padding)
                    )
                }
            }
        }
    }
}
