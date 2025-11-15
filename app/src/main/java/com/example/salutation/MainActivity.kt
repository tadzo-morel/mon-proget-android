package com.example.salutation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.salutation.ui.theme.SalutationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SalutationTheme {
                Surface {
                    ComposantPreview()
                }

            }
        }
    }
}

@Composable
fun Composant(){
    Column (
        modifier = Modifier.padding(20.dp)
    ){
        Text("Register", fontWeight = FontWeight.Bold, fontSize = 32.sp)
        Spacer(modifier = Modifier.height(20.dp))
        Row {
            OutlinedTextField(
                value = "",
                onValueChange = {},
                label = {Text("firstName")},
                modifier = Modifier.width(170.dp)

                )
            Spacer(modifier = Modifier.width(30.dp))
            OutlinedTextField(
                value = "",
                onValueChange = {},
                label = {Text("lastName")},
                modifier = Modifier.width(170.dp)


                )

        }
        Spacer(modifier = Modifier.height(20.dp))
        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = {Text("Email")},
            modifier = Modifier.fillMaxWidth()

            )
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = {Text("Password")},
            modifier = Modifier.fillMaxWidth()

            )
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = {},
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("register")

        }
    }
}
@Preview(showSystemUi = true, device = "spec:width=411dp,height=891dp")
@Composable
fun ComposantPreview(){
    Composant()

}