package com.example.navigationapp.ui.screen

import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.navigationapp.data.model.Item
import com.example.navigationapp.ui.navigation.AppScreens
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Composable
fun HomeScreen(navController: NavController) {
    // Data dummy untuk ditampilkan
    val items = listOf(
        Item(1, "Laptop Pro", "Laptop canggih untuk profesional.", "url_gambar_1"),
        Item(2, "Mouse Gaming", "Mouse dengan presisi tinggi.", "url_gambar_2"),
        Item(3, "Keyboard Mechanical", "Keyboard dengan feel ketik terbaik.", "url_gambar_3")
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Text("Daftar Produk", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(16.dp))
        }
        items(items) { item ->
            ListItem(
                headlineContent = { Text(item.title, fontWeight = FontWeight.SemiBold) },
                supportingContent = { Text(item.description) },
                modifier = Modifier.clickable {
                    // 1. Ubah objek Item menjadi String JSON
                    val itemJson = Json.encodeToString(item)
                    // 2. Encode string JSON agar aman untuk URL
                    val encodedJson = Uri.encode(itemJson)
                    // 3. Navigasi ke layar detail dengan membawa data
                    navController.navigate("${AppScreens.DETAIL_SCREEN}/$encodedJson")
                }
            )
            Divider()
        }
    }
}
