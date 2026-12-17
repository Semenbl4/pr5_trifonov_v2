package com.example.pr5_trifonov.data

data class Product(
    val id: Int,
    val title: String,
    val category: String,
    val price: Double,
    val weight: String,
    val expiryDate: String,
    val storePhone: String,
    val description: String
)

object ProductRepository {
    val products = listOf(
        Product(
            id = 1,
            title = "Молоко отборное 3.2%",
            category = "Молочные продукты",
            price = 89.90,
            weight = "930 мл",
            expiryDate = "10 суток",
            storePhone = "+78005553535",
            description = "Натуральное пастеризованное молоко от фермерского хозяйства."
        ),
        Product(
            id = 2,
            title = "Хлеб Бородинский",
            category = "Выпечка",
            price = 54.50,
            weight = "400 г",
            expiryDate = "5 суток",
            storePhone = "+78005553535",
            description = "Ржано-пшеничный заварной хлеб с кориандром."
        ),
        Product(
            id = 3,
            title = "Яблоки Гренни Смит",
            category = "Фрукты и овощи",
            price = 149.00,
            weight = "1 кг",
            expiryDate = "30 суток",
            storePhone = "+78005553535",
            description = "Свежие зеленые яблоки кисло-сладкого вкуса."
        )
    )

    fun getProductById(id: Int): Product {
        return products.find { it.id == id } ?: products.first()
    }
}