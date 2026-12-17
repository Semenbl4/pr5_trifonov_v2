package com.example.pr5_trifonov.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.pr5_trifonov.data.Product
import com.example.pr5_trifonov.ui.theme.AppStyles

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(productId: Int, navController: NavHostController) {
    val product = when (productId) {
        1 -> Product(1, "Молоко отборное 3.2%", "Молочные продукты", 89.90, "930 мл", "10 суток", "Натуральное пастеризованное молоко.")
        2 -> Product(2, "Хлеб Бородинский", "Выпечка", 54.50, "400 г", "5 суток", "Ржано-пшеничный заварной хлеб с кориандром.")
        else -> Product(3, "Яблоки Гренни Смит", "Фрукты и овощи", 149.00, "1 кг", "30 суток", "Свежие зеленые яблоки кисло-сладкого вкуса.")
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("О товаре") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(text = product.title, style = AppStyles.CardTitle)
            Text(text = "Цена: ${product.price} ₽", style = AppStyles.PriceTag)
            Text(text = "Категория: ${product.category}", style = AppStyles.DetailLabel)
            Text(text = "Вес / Объем: ${product.weight}", style = AppStyles.DetailLabel)
            Text(text = "Срок годности: ${product.expiryDate}", style = AppStyles.DetailLabel)
            HorizontalDivider()
            Text(text = product.description, style = AppStyles.DetailLabel)
        }
    }
}