package com.example.firstcomposeproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.firstcomposeproject.ui.theme.AppBarPurple
import com.example.firstcomposeproject.ui.theme.FirstComposeProjectTheme

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        setContent {
            FirstComposeProjectTheme {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text(text = getString(R.string.app_name)) },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = AppBarPurple,
                                titleContentColor = Color.White
                            )
                        )
                    }
                ) { innerPadding ->

                    ContactDetails(
                        contact = testContact,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


private val testContact = Contact(
    name = "Евгений",
    surname = "Андреевич",
    familyName = "Лукашин",
    imageRes = null,
    isFavorite = true,
    phone = "+7 495 495 95 95",
    address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
    email = "ELukashin@practicum.ru"
)