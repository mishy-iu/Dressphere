package com.mitchelle.dressphere.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mitchelle.dressphere.data.UserDatabase
import com.mitchelle.dressphere.repository.UserRepository
import com.mitchelle.dressphere.ui.screens.about.AboutScreen
import com.mitchelle.dressphere.ui.screens.auth.LoginScreen
import com.mitchelle.dressphere.ui.screens.auth.RegisterScreen
import com.mitchelle.dressphere.ui.screens.cart.CartScreen
import com.mitchelle.dressphere.ui.screens.cart.CartViewModel
import com.mitchelle.dressphere.ui.screens.category.CategoryScreen
import com.mitchelle.dressphere.ui.screens.checkout.CheckoutScreen
import com.mitchelle.dressphere.ui.screens.detail.DetailScreen

import com.mitchelle.dressphere.ui.screens.form.FormScreen
import com.mitchelle.dressphere.ui.screens.home.HomeScreen
import com.mitchelle.dressphere.ui.screens.intent.IntentScreen
import com.mitchelle.dressphere.ui.screens.item.ItemScreen
import com.mitchelle.dressphere.ui.screens.product.AddProductScreen
import com.mitchelle.dressphere.ui.screens.product.EditProductScreen
import com.mitchelle.dressphere.ui.screens.product.ProductListScreen
import com.mitchelle.dressphere.ui.screens.profile.ProfileScreen

import com.mitchelle.dressphere.ui.screens.splash.SplashScreen
import com.mitchelle.dressphere.viewmodel.AuthViewModel
import com.mitchelle.dressphere.viewmodel.ProductViewModel

@RequiresApi(Build.VERSION_CODES.Q)
@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUT_SPLASH,
    productViewModel: ProductViewModel = viewModel(),
) {

    val context = LocalContext.current

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(ROUT_HOME) {
            HomeScreen(navController)
        }
        composable(ROUT_ABOUT) {
            AboutScreen(navController)
        }
        composable(ROUT_SPLASH) {
            SplashScreen(navController)
        }
        composable(ROUT_CATEGORY) {
            CategoryScreen(navController)
        }
        composable(ROUT_DETAIL) {
            DetailScreen(navController)
        }
        composable(ROUT_ITEM) {
            ItemScreen(navController)
        }
        composable(ROUT_INTENT) {
            IntentScreen(navController)
        }
        composable(ROUT_FORM) {
            FormScreen(navController)
        }

        composable(ROUT_PROFILE) {
            ProfileScreen(navController)
        }



        //cart

        composable(ROUT_CART) {
            val cartViewModel: CartViewModel = viewModel()
            CartScreen(viewModel = cartViewModel, navController = navController)
        }
        composable(ROUT_CHECKOUT) {
            val cartViewModel: CartViewModel = viewModel()
            CheckoutScreen(viewModel = cartViewModel, navController = navController)
        }


















        //AUTHENTICATION

        // Initialize Room Database and Repository for Authentication

        val appDatabase = UserDatabase.getDatabase(context)
        val authRepository = UserRepository(appDatabase.userDao())
        val authViewModel: AuthViewModel = AuthViewModel(authRepository)
        composable(ROUT_REGISTER) {
            RegisterScreen(authViewModel, navController) {
                navController.navigate(ROUT_LOGIN) {
                    popUpTo(ROUT_REGISTER) { inclusive = true }
                }
            }
        }

        composable(ROUT_LOGIN) {
            LoginScreen(authViewModel, navController) {
                navController.navigate(ROUT_HOME) {
                    popUpTo(ROUT_LOGIN) { inclusive = true }
                }
            }
        }
        //end of authentication


        //PRODUCTS

        composable(ROUT_ADD_PRODUCT) {
            AddProductScreen(navController, productViewModel)
        }

        composable(ROUT_PRODUCT_LIST) {
            ProductListScreen(navController, productViewModel)
        }
        composable(
            route = ROUT_EDIT_PRODUCT,
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId")
            if (productId != null) {
                EditProductScreen(productId, navController, productViewModel)
            }
        }



    }
}