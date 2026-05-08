package carvalho.zanini.ponderada1

import android.os.Bundle
import androidx.annotation.DrawableRes
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random
import androidx.compose.ui.tooling.preview.Preview
import carvalho.zanini.ponderada1.ui.theme.Ponderada1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Ponderada1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LancadorDeDadosApp()
                }
            }
        }
    }
}

@Composable
fun LancadorDeDadosApp() {
    var dadoSelecionado by remember { mutableStateOf("D6") }
    var resultado by remember { mutableStateOf("Clique no botão para lançar o dado") }
    var imagemDoDado by remember { mutableStateOf<Int?>(null) }
    var descricaoImagemDoDado by remember { mutableStateOf("") }

    val dados = listOf("D6", "D10", "D20", "D100")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Lançador de Dados",
            fontSize = 28.sp,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Escolha o tipo de dado:",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            dados.forEach { dado ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    RadioButton(
                        selected = (dadoSelecionado == dado),
                        onClick = {
                            dadoSelecionado = dado
                            resultado = "Clique no botão para lançar o dado"
                            imagemDoDado = null
                            descricaoImagemDoDado = ""
                        }
                    )
                    Text(
                        text = dado,
                        fontSize = 14.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                val valorSorteado = when (dadoSelecionado) {
                    "D6" -> Random.nextInt(1, 7)
                    "D10" -> Random.nextInt(1, 11)
                    "D20" -> Random.nextInt(1, 21)
                    "D100" -> Random.nextInt(1, 101)
                    else -> 0
                }

                resultado = "Resultado do $dadoSelecionado: $valorSorteado"
                imagemDoDado = imagemParaResultado(dadoSelecionado, valorSorteado)
                descricaoImagemDoDado = if (dadoSelecionado == "D6") {
                    "Face $valorSorteado do dado D6"
                } else {
                    ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Lançar dado")
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = resultado,
            fontSize = 20.sp,
            style = MaterialTheme.typography.bodyLarge
        )

        imagemDoDado?.let { imagem ->
            Spacer(modifier = Modifier.height(20.dp))

            Image(
                painter = painterResource(id = imagem),
                contentDescription = descricaoImagemDoDado,
                modifier = Modifier.size(128.dp)
            )
        }
    }
}

@DrawableRes
private fun imagemParaResultado(dadoSelecionado: String, valorSorteado: Int): Int? {
    if (dadoSelecionado != "D6") {
        return null
    }

    return when (valorSorteado) {
        1 -> R.drawable.dado_face_1
        2 -> R.drawable.dado_face_2
        3 -> R.drawable.dado_face_3
        4 -> R.drawable.dado_face_4
        5 -> R.drawable.dado_face_5
        6 -> R.drawable.dado_face_6
        else -> null
    }
}

@Preview(showBackground = true)
@Composable
fun LancadorDeDadosPreview() {
    Ponderada1Theme {
        LancadorDeDadosApp()
    }
}
