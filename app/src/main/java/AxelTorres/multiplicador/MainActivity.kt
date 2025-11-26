package AxelTorres.multiplicador

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import AxelTorres.multiplicador.ui.theme.MultiplicadorTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MultiplicadorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Multiplicador(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Multiplicador(modifier: Modifier = Modifier) {

    // VARIABLES DE ESTADO
    var number1 by rememberSaveable { mutableStateOf(Random.nextInt(1, 10)) }
    var number2 by rememberSaveable { mutableStateOf(Random.nextInt(1, 10)) }
    var userAnswer by rememberSaveable { mutableStateOf("") }
    var message by rememberSaveable { mutableStateOf("") }
    var showDialog by rememberSaveable { mutableStateOf(false) }

    var streak by rememberSaveable { mutableStateOf(0) }

    val correctAnswer = number1 * number2

    // LÓGICA DE REINICIO
    // Esta función se encarga de cambiar los números y limpiar la caja de texto
    fun resetGame() {
        number1 = Random.nextInt(1, 10)
        number2 = Random.nextInt(1, 10)
        userAnswer = ""
        message = ""
    }

    // ALERTA (DIALOG)
    if (showDialog) {
        AlertDialog(
            onDismissRequest = {
                showDialog = false
                resetGame() // Si cierra dando clic afuera, también cambiamos los números
            },
            title = { Text(text = "Resultado") },
            text = { Text(text = message) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDialog = false
                        resetGame()
                    }
                ) {
                    Text("Continuar")
                }
            }
        )
    }

    // INTERFAZ GRÁFICA
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            Text(
                text = "Racha: $streak \uD83D\uDD25",
                style = TextStyle(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // BLOQUE DE MULTIPLICACIÓN
        val numberStyle = TextStyle(fontSize = 48.sp, fontWeight = FontWeight.Bold)

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = "$number1", style = numberStyle)
            Text(text = " x ", style = numberStyle, modifier = Modifier.padding(horizontal = 16.dp))
            Text(text = "$number2", style = numberStyle)
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "=", style = numberStyle)
        Spacer(modifier = Modifier.height(16.dp))

        // CAJA DE TEXTO
        OutlinedTextField(
            value = userAnswer,
            onValueChange = { userAnswer = it },
            label = { Text("Ingresa tu respuesta") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // BOTÓN REVISAR
        Button(onClick = {
            val userAnswerInt = userAnswer.toIntOrNull()

            if (userAnswerInt != null) {
                if (userAnswerInt == correctAnswer) {
                    // Si atina
                    message = "¡Correcto!"
                    streak++ // Aumenta la racha
                } else {
                    // Si falla
                    message = "Incorrecto. Era $correctAnswer."
                    streak = 0 // Reinicia la racha a cero
                }
                showDialog = true
            }
        }) {
            Text("Revisar")
        }

        Spacer(modifier = Modifier.weight(1.5f))
    }
}

@Preview(showBackground = true)
@Composable
fun MultiplicadorPreview() {
    MultiplicadorTheme {
        Multiplicador()
    }
}