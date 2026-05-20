package com.example.pdm_labo_04.Navegation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pdm_labo_04.View.Greeting
import com.example.pdm_labo_04.ViewModel.GeneralViewModel

import kotlinx.serialization.Serializable

@Serializable
object NavHome

@Serializable
object NavListado

@Composable
fun Nav() {
    val navController = rememberNavController()
    val viewModel: GeneralViewModel = viewModel()

    NavHost(navController = navController, startDestination = NavHome) {
        composable<NavHome> {
            Greeting(NavController, viewModel = viewModel)
        }
        //composable<NavListado> {
            //Lista(navController)
        }
    }
