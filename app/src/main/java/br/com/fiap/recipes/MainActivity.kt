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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.fiap.recipes.ui.theme.RecipesTheme
import br.com.fiap.recipes.ui.theme.poppinsFamily

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecipesTheme {
                InicialScreen()
                }
            }
        }
    }

    @Composable
    fun InicialScreen(){
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    color = MaterialTheme.colorScheme.background
                )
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
                        containerColor = MaterialTheme.colorScheme.primary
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
                        containerColor = MaterialTheme.colorScheme.primary
                    )
            ) {
            }
            Column (
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
                    .background(color = MaterialTheme.colorScheme.background)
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
                        .background(color = MaterialTheme.colorScheme.background)
                ) {
                    Text(
                        text = stringResource(R.string.app_description),
                        color = MaterialTheme.colorScheme.secondary,
                        style = MaterialTheme.typography.titleSmall
                    )
                    Text(
                        text = stringResource(R.string.app_title),
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.displayLarge,
                        modifier = Modifier
                            .padding(top = 8.dp, bottom = 8.dp)
                    )

                    Row {
                        Button(
                            onClick = {},
                            colors = ButtonDefaults
                                .buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary
                                ),
                                    border = BorderStroke(
                                        width = 1.dp,
                                        color = MaterialTheme.colorScheme.tertiary
                                    ),
                                    modifier = Modifier
                                        .size(width = 130.dp, height = 50.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.button_login),
                                fontSize = 16.sp,
                                color = MaterialTheme.colorScheme.onPrimary,
                                fontWeight = FontWeight.Bold
                            )

                        }
                        Spacer(modifier = Modifier.padding(8.dp))
                        Button(
                            onClick = {},
                            colors = ButtonDefaults
                            .buttonColors(
                            containerColor = MaterialTheme.colorScheme.tertiary
                            ),
                            border = BorderStroke(
                                width = 1.dp,
                                color = MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier
                                .size(width = 130.dp, height = 50.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.button_sign_up),
                                fontSize = 16.sp,
                                color = MaterialTheme.colorScheme.onTertiary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }

    @Composable
    @Preview(
        showSystemUi = true,
        showBackground = true,
        uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES
    )
    fun InicialScreenPreview(){
        RecipesTheme {
            InicialScreen()
        }
    }