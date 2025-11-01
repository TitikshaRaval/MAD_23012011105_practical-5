package com.example.mad_23012011105_practical_5.screen

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.mad_23012011105_practical_5.R
import com.example.mad_23012011105_practical_5.screen.components.CustomButton
import com.example.mad_23012011105_practical_5.screen.components.FormField
import com.example.mad_23012011105_practical_5.ui.theme.MAD_23012011105_practical5Theme

@Composable
fun LoginScreen(context: Context, navController: NavController) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            LoginUI(navController = navController)
        }
    }
}

@Composable
fun LoginUI(navController: NavController) {
    var email by remember { mutableStateOf("titiksha") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp)
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        // Logo
        Image(
            painter = painterResource(id = R.drawable.guni_pink_logo),
            contentDescription = "GUNI Pink Logo",
            modifier = Modifier
                .height(150.dp)
                .align(Alignment.CenterHorizontally),
            contentScale = ContentScale.Fit
        )

        // Card container
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(5.dp),
            colors = CardDefaults.cardColors(containerColor = Color(223, 235, 255))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Spacer(modifier = Modifier.height(40.dp))

                // Email Row
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Email",
                        modifier = Modifier.width(100.dp)
                    )
                    FormField(
                        label = "Email",
                        textState = email,
                        onTextChange = { email = it },
                        isNumber = false
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Password Row
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Password",
                        modifier = Modifier.width(100.dp)
                    )
                    FormField(
                        label = "Password",
                        textState = password,
                        onTextChange = { password = it },
                        isPasswordField = true
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Forgot Password?",
                    modifier = Modifier.align(Alignment.End)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Login Button
                CustomButton(
                    label = "Login",
                    onClick = {
                        // Example navigation (optional)
                        // navController.navigate("home")
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Signup text
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Don't have an account? ", fontSize = 16.sp)
            Text(
                text = "SIGN UP",
                color = colorResource(R.color.pink),
                modifier = Modifier.padding(start = 4.dp)
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun LoginScreenPreview() {
    MAD_23012011105_practical5Theme {
        LoginUI(navController = rememberNavController())
    }
}
