package com.dmark123.examenplats

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.dmark123.examenplats.Navigation.AppNavigation
import com.dmark123.examenplats.ui.theme.ExamenPlatsTheme
import com.dmark123.examenplats.Data.Local.PreferencesManager
import com.dmark123.examenplats.Data.Local.db.AppDatabase
import com.dmark123.examenplats.Data.Local.repository.AssetRepository
import com.dmark123.examenplats.Data.network.api.CoinCapApiService
import com.dmark123.examenplats.ui.viewmodel.AssetDetailViewModel
import com.dmark123.examenplats.ui.viewmodel.AssetsViewModel
import com.dmark123.examenplats.ui.viewmodel.ViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // --- Crear instancias para el repositorio ---
        val context = this
        val database = Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "crypto_db"
        ).build()

        val api = CoinCapApiService.create()
        val prefs = PreferencesManager(context)
        val repository = AssetRepository(api, database.assetDao(), prefs)

        val factory = ViewModelFactory(repository)

        val assetsViewModel = ViewModelProvider(this, factory)[AssetsViewModel::class.java]
        val assetDetailViewModel = ViewModelProvider(this, factory)[AssetDetailViewModel::class.java]

        setContent {
            ExamenPlatsTheme {
                val navController = rememberNavController()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavigation(
                        modifier = Modifier.padding(innerPadding),
                        navController = navController,
                        assetsViewModel = assetsViewModel,
                        assetDetailViewModel = assetDetailViewModel
                    )
                }
            }
        }
    }
}
