package com.example.myapplication

import android.os.Bundle
import android.view.View
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController

@Composable
fun FirstFragmentScreen(modifier: Modifier = Modifier, viewModel: LoginViewModel, navController: NavController) {

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Text(
            text = "Sign in",
            modifier = Modifier.padding(bottom = 16.dp)
        )

        var login by remember { mutableStateOf("") }

        TextField(
            value = login,
            onValueChange = { newText -> login = newText },
            label = { Text("Enter login") },
            modifier = Modifier
        )

        var password by remember { mutableStateOf("") }

        TextField(
            value = password,
            onValueChange = { newText -> password = newText },
            label = { Text("Enter password") },
            modifier = Modifier
        )

        Button(
            onClick = {
                if (login.isNotEmpty() && password.isNotEmpty()) {
                    viewModel.login(login, password)
                }

                if (viewModel.loginResult.value == true) {
                    navController.navigate(R.id.action_firstFragment_to_secondFragment)
                }
            }
        ) {
            Text(
                text = "Next"
            )
        }
    }
}