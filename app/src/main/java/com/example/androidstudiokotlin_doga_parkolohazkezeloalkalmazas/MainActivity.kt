package com.example.androidstudiokotlin_doga_parkolohazkezeloalkalmazas

import android.R
import android.content.Context
import android.os.Bundle
import android.widget.Toast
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
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.androidstudiokotlin_doga_parkolohazkezeloalkalmazas.ui.theme.AndroidStudioKotlin_Doga_ParkoloHazKezeloAlkalmazasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme{
                ParkingLot()
            }
        }
    }
}

@Composable
fun ParkingLot() {
    val context = LocalContext.current

    val preferences = remember {
        context.getSharedPreferences("parkolo_beallitasok", Context.MODE_PRIVATE)
    }

    val db = remember {
        ParkingDatabaseHelper(context.applicationContext)
    }

    var parking by remember {
        mutableStateOf(db.getAllParking())
    }

    var plate by remember {
        mutableStateOf("")
    }

    var arrival_time by remember {
        mutableStateOf("")
    }

    var departure_time by remember {
        mutableStateOf(null)
    }

    var fee by remember {
        mutableStateOf(null)
    }

    var plateError: Boolean by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(16.dp)
    ) {
        Text(
            text = "Parkoló nyilvántartó",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(20.dp))

        Text(
            text = "Jelenleg parkoló autók száma: ${parking.size}"
        )

        Spacer((Modifier.height(10.dp)))

        OutlinedTextField(
            value = plate,
            onValueChange = {plate = it},
            label = {Text("Autó rendszáma")},
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(Modifier.height(8.dp))

        Button(

            enabled = plate.isNotBlank(),
            onClick = {
                plateError = plate.isBlank()

                if (plateError) {
                    Toast.makeText(
                        context, "Add meg az autó rendszámát!",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    db.addCars(
                        plate.trim()
                    )
                }
                parking = db.getAllParking()
                plate = ""
            }
        ) {
            Text(
                text = "Behajtás"
            )
        }

        Spacer(Modifier.height(10.dp))

        if (parking.isEmpty()) {Text("Még nincs behajtott autó.")}

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(parking, key = {it.id}) {parkolo ->
                Card(modifier = Modifier.fillMaxSize()) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = parkolo.plate,
                            style = MaterialTheme.typography.titleMedium
                        )
                        //Text(
                        //   text = "Érkezés ideje ${arrival_time}"
                        //)
                        Row {
                            TextButton(
                                onClick = {
                                    db.deleteParking(parkolo.id)
                                    parking = db.getAllParking()
                                }
                            ) { Text("Távozás")}
                        }
                    }
                }
            }
        }
    }
}