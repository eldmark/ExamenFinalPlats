package com.dmark123.examenplats.Navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.dmark123.examenplats.Pages.AssetDetailScreen
import com.dmark123.examenplats.Pages.AssetsListScreen
import com.dmark123.examenplats.ui.viewmodel.AssetDetailViewModel
import com.dmark123.examenplats.ui.viewmodel.AssetsViewModel

@Composable
fun AppNavigation(
    navController: NavHostController,
    assetsViewModel: AssetsViewModel,
    assetDetailViewModel: AssetDetailViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "assets_list",
        modifier = modifier
    ) {
        composable("assets_list") {
            AssetsListScreen(
                viewModel = assetsViewModel,
                onAssetClick = { assetId ->
                    navController.navigate("asset_detail/$assetId")
                },
                onOfflineClick = {
                    // Cargar datos localmente (offline)
                    assetsViewModel.loadAssets(forceRemote = false)
                }
            )
        }

        composable("asset_detail/{assetId}") { backStackEntry ->
            val assetId = backStackEntry.arguments?.getString("assetId") ?: return@composable
            AssetDetailScreen(
                viewModel = assetDetailViewModel,
                assetId = assetId,
                onBackClick = {
                    navController.popBackStack()
                }

            )
        }
    }
}
