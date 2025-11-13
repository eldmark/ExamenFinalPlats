package com.dmark123.examenplats.Navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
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
        startDestination = AssetsListRoute,
        modifier = modifier
    ) {
        composable<AssetsListRoute> {
            AssetsListScreen(
                viewModel = assetsViewModel,
                onAssetClick = { assetId ->
                    navController.navigate(AssetDetailRoute(assetId = assetId))
                },
                onOfflineClick = {
                    // Cargar datos localmente (offline)
                    assetsViewModel.loadAssets(forceRemote = false)
                }
            )
        }

        composable<AssetDetailRoute> { backStackEntry ->
            val assetDetailRoute = backStackEntry.toRoute<AssetDetailRoute>()
            AssetDetailScreen(
                viewModel = assetDetailViewModel,
                assetId = assetDetailRoute.assetId,
                onBackClick = {
                    navController.popBackStack()
                }

            )
        }
    }
}
