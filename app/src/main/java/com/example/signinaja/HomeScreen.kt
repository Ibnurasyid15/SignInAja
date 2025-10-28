package com.example.signinaja

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(onNavigateToDetails: (productName: String, quantity: Int) -> Unit) {
    // State untuk input
    var productName by remember { mutableStateOf("") }
    var quantityInput by remember { mutableStateOf("") }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Form Pemesanan", style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(32.dp))

        // Input Nama Produk
        OutlinedTextField(
            value = productName,
            onValueChange = { productName = it },
            label = { Text("Nama Produk") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(16.dp))

        // Input Jumlah (Quantity)
        OutlinedTextField(
            value = quantityInput,
            onValueChange = {
                if (it.all { char -> char.isDigit() }) {
                    quantityInput = it
                }
            },
            label = { Text(text = "Jumlah (Qty)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(32.dp))

        // Tombol Submit
        Button(
            onClick = {
                val quantity = quantityInput.toIntOrNull() ?: 0
                if (productName.isNotBlank() && quantity > 0) {
                    onNavigateToDetails(productName, quantity)
                } else {
                    Toast.makeText(context, "Harap isi Nama Produk & Jumlah yang valid.", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Lihat Detail Pesanan")
        }
    }
}