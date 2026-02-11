package br.com.fiap.recipes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.fiap.recipes.ui.theme.RecipesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecipesTheme {

                }
            }
        }
    }

    @Composable
    fun InicialScreen(){
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color(0xFFFFFFFF))

        ) {
            Card (
                modifier = Modifier
                    .width(160.dp)
                    .height(85.dp)
                    .align(alignment = Alignment.TopEnd),
                shape = RoundedCornerShape(
                    bottomStart = 120.dp
                ),
                colors = CardDefaults
                    .cardColors(
                        containerColor = Color(0xFFED1459)
                    )
            ) {
            }
            Card (
                modifier = Modifier
                    .width(160.dp)
                    .height(85.dp)
                    .align(alignment = Alignment.BottomStart),
                shape = RoundedCornerShape(
                    topEnd = 120.dp
                ),
                colors = CardDefaults
                    .cardColors(
                        containerColor = Color(0xFFED1459)
                    )
            ) {
            }
            Column (
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
                    .background(color = Color(0xFFFFFFFF))
                    .align(Alignment.Center)


            ) {
                Image(
                painter = painterResource(R.drawable.cooking),
                contentDescription = "Imagem de uma mulher cozinhando",
                modifier = Modifier
                    .size(200.dp)
                    .align(Alignment.CenterHorizontally)
            )
                Spacer(
                    modifier = Modifier.height(100.dp))
                Column (
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(color = Color.White)

                ) {
                    Text(
                        text = "UNLIMITED PREMIUM RECIPES",
                        fontSize = 16.sp,
                        color = Color(0xFF868080),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Start \nCooking",
                        fontSize = 64.sp,
                        lineHeight = 54.sp,
                        color = Color(0xFFED1459),
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .padding(top = 8.dp, bottom = 8.dp)


                    )

                    Row {
                        Button(
                            onClick = {},
                            colors = ButtonDefaults
                                .buttonColors(
                                    containerColor = Color(0xFFED1459)
                                ),
                                    border = BorderStroke(
                                        width = 1.dp,
                                        color = Color(0xFFFFC107)
                                    ),
                                    modifier = Modifier
                                        .size(width = 130.dp, height = 50.dp)
                        ) {
                            Text(
                                text = "Login",
                                fontSize = 16.sp,
                                color = Color(0xFFFFFFFF),
                                fontWeight = FontWeight.Bold
                            )

                        }
                        Spacer(modifier = Modifier.padding(8.dp))
                        Button(
                            onClick = {},
                            colors = ButtonDefaults
                            .buttonColors(
                            containerColor = Color(0xFFFFC107)
                            ),
                            border = BorderStroke(
                                width = 1.dp,
                                color = Color(0xFFED1459)
                            ),
                            modifier = Modifier
                                .size(width = 130.dp, height = 50.dp)
                        ) {
                            Text(
                                text = "Sign Up",
                                fontSize = 16.sp,
                                color = Color(0xFFED1459),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }

    @Composable
    @Preview(showSystemUi = true, showBackground = true)
    fun InicialScreenPreview(){
        RecipesTheme {
            InicialScreen()
        }
    }