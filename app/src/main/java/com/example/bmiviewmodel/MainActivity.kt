package com.example.bmiviewmodel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.bmiviewmodel.ui.theme.BMIviewmodelTheme
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BMIviewmodelTheme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    BMIcalculator(
                        modifier = Modifier.padding(innerPadding)

                    )


                }
            }
        }
    }
}


@Composable
fun BMIcalculator(modifier: Modifier = Modifier, bmiViewModel: BmiViewModel = viewModel()) {
    Column (
        modifier = modifier.padding(all = 16.dp),

        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "BMI calculator",
            style=MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = bmiViewModel.heightInput,
            onValueChange = { bmiViewModel.heightInput=it},
            label={Text("Height")},
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType =
                    KeyboardType.Number
            ),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = bmiViewModel.weightInput,
            onValueChange = {bmiViewModel.weightInput=it},
            label={Text("Weight")},
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            modifier = Modifier.fillMaxWidth()
        )


        Text("BMI: %.2f".format(bmiViewModel.bmi),
            style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
            )
    }
}
