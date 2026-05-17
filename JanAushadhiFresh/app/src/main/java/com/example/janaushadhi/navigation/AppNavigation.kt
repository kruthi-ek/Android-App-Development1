package com.example.janaushadhi.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.janaushadhi.R
import com.example.janaushadhi.screens.CartScreen
import com.example.janaushadhi.screens.ChatScreen
import com.example.janaushadhi.screens.HomeScreen
import com.example.janaushadhi.screens.LoginScreen
import com.example.janaushadhi.screens.MedicineDetailScreen
import com.example.janaushadhi.screens.OrderSuccessScreen
import com.example.janaushadhi.screens.OtpScreen
import com.example.janaushadhi.screens.ProfileScreen
import com.example.janaushadhi.screens.SplashScreen
import com.example.janaushadhi.screens.RegisterScreen
import com.example.janaushadhi.screens.OrderHistoryScreen
import com.example.janaushadhi.ThemeViewModel
import com.example.janaushadhi.screens.StoreLocatorScreen
import com.example.janaushadhi.screens.PaymentScreen
import com.example.janaushadhi.screens.TrackOrderScreen
import com.example.janaushadhi.screens.MapScreen

@Composable
fun AppNavigation(    themeViewModel: ThemeViewModel
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        composable("stores") {

            MapScreen(

                onBackClick = {

                    navController.popBackStack()

                }

            )

        }
        composable("map") {

            MapScreen(

                onBackClick = {

                    navController.popBackStack()

                }

            )

        }
        composable("orders") {

            OrderHistoryScreen(

                onBackClick = {

                    navController.popBackStack()

                },

                onTrackOrderClick = {

                    navController.navigate("trackOrder")

                }

            )

        }

        composable("splash") {
            SplashScreen(

                onSplashFinished = { isLoggedIn ->

                    if (isLoggedIn) {

                        navController.navigate("home") {

                            popUpTo("splash") {
                                inclusive = true
                            }

                        }

                    } else {

                        navController.navigate("login") {

                            popUpTo("splash") {
                                inclusive = true
                            }

                        }

                    }

                }

            )

        }

        composable("login") {
            LoginScreen(

                onLoginClick = {

                    navController.navigate("home")

                },

                onRegisterClick = {

                    navController.navigate("register")

                }

            )

        }

        composable("otp") {

            OtpScreen(

                onVerifyClick = {

                    navController.navigate("home")

                }

            )

        }
        composable("register") {

            RegisterScreen(

                onRegisterSuccess = {

                    navController.navigate("home") {

                        popUpTo("register") {
                            inclusive = true
                        }

                    }

                },

                onLoginClick = {

                    navController.popBackStack()

                }

            )

        }
            composable("home") {

                HomeScreen(
                    themeViewModel = themeViewModel,

                    onHomeClick = {

                        navController.navigate("home")

                    },

                    onCartClick = {

                        navController.navigate("cart")

                    },

                    onProfileClick = {

                        navController.navigate("profile")

                    },

                    onChatClick = {

                        navController.navigate("chat")

                    },

                    onOrdersClick = {

                        navController.navigate("orders")

                    },

                    onStoreLocatorClick = {

                        navController.navigate("stores")

                    },

                    onMedicineClick = { name, price, image ->

                        navController.navigate(
                            "details/$name/$price/$image"
                        )

                    }

                )

            }

        composable("cart") {

            CartScreen(

                onBackClick = {

                    navController.popBackStack()

                },

                onCheckoutClick = { total ->

                    navController.navigate(
                        "payment/$total"
                    )

                }

            )

        }
        composable("payment/{total}") { backStackEntry ->

            val total =
                backStackEntry.arguments
                    ?.getString("total")
                    ?: "₹0"

            PaymentScreen(

                totalAmount = total,

                onPaymentSuccess = {

                    navController.navigate("success")

                },

                onBackClick = {

                    navController.popBackStack()

                }

            )

        }

        composable("success") {

            OrderSuccessScreen(

                onContinueClick = {

                    navController.navigate("home") {

                        popUpTo("home") {
                            inclusive = true
                        }

                    }

                }

            )

        }

        composable("profile") {

            ProfileScreen(


                themeViewModel = themeViewModel,

                onStoresClick = {

                    navController.navigate("stores")

                },

                onBackClick = {

                    navController.popBackStack()

                },

                onOrdersClick = {

                    navController.navigate("orders")

                },

                onLogoutClick = {

                    navController.navigate("login") {

                        popUpTo("home") {
                            inclusive = true
                        }

                    }

                }

            )

        }

        composable("chat") {

            ChatScreen(

                onBackClick = {

                    navController.popBackStack()

                }

            )

        }
        composable("trackOrder") {

            TrackOrderScreen(

                onBackClick = {

                    navController.popBackStack()

                }

            )

        }

        composable(
            "details/{name}/{price}/{image}"
        ) { backStackEntry ->

            val name =
                backStackEntry.arguments?.getString("name")
                    ?: ""

            val price =
                backStackEntry.arguments?.getString("price")
                    ?: ""

            val image =
                backStackEntry.arguments?.getString("image")
                    ?.toIntOrNull()
                    ?: R.drawable.paracetamol

            MedicineDetailScreen(

                medicineName = name,

                medicinePrice = price,

                medicineImage = image,

                onBackClick = {

                    navController.popBackStack()

                }

            )

        }

    }

}