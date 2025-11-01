package com.example.mad_23012011105_practical_5.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.mad_23012011105_practical_5.R
import com.example.mad_23012011105_practical_5.screen.components.CustomButton
import com.example.mad_23012011105_practical_5.screen.components.FormField
import com.example.mad_23012011105_practical_5.ui.theme.MAD_23012011105_practical5Theme

@Composable
fun RegistrationScreen(navController: NavController) {
    MAD_23012011105_practical5Theme {
        RegisterUI(
            onRegisterClick = {
                navController.navigate("login")
            },
            onLoginClick = {
                navController.navigate("login")
            }
        )
    }
}

@Composable
fun RegisterUI(
    onRegisterClick: () -> Unit,
    onLoginClick: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.guni_pink_logo),
            contentDescription = "GUNI Pink Logo",
            modifier = Modifier.height(100.dp),
            contentScale = ContentScale.Fit
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Create an Account",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                FormField(label = "Name", textState = name, onTextChange = { name = it })
                FormField(label = "Email", textState = email, onTextChange = { email = it })
                FormField(label = "Phone Number", textState = phone, onTextChange = { phone = it }, isNumber = true)
                FormField(label = "City", textState = city, onTextChange = { city = it })
                FormField(label = "Password", textState = password, onTextChange = { password = it }, isPasswordField = true)
                FormField(label = "Confirm Password", textState = confirmPassword, onTextChange = { confirmPassword = it }, isPasswordField = true)
            }
        }

        CustomButton(
            label = "Register",
            onClick = onRegisterClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp, start = 24.dp, end = 24.dp)
        )

        Row(
            modifier = Modifier.padding(top = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Already have an account? ")
            Text(
                text = "LOGIN",
                color = colorResource(R.color.pink),
                modifier = Modifier
                    .padding(start = 4.dp)
                    .clickable { onLoginClick() }
            )
        }
    }
}


@Preview(showSystemUi = true)
@Composable
fun RegisterUIPreview() {
    MAD_23012011105_practical5Theme {
        RegisterUI(onRegisterClick = {}, onLoginClick = {})
    }
}
