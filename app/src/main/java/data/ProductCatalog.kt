package com.example.techstore.data

import com.example.techstore.model.Product

object ProductCatalog {

    val products = listOf(
        Product(
            id = 1,
            name = "Ноутбук",
            price = 50000,
            description = "Для работы и учёбы"
        ),
        Product(
            id = 2,
            name = "Смартфон",
            price = 30000,
            description = "Для повседневных задач"
        ),
        Product(
            id = 3,
            name = "Наушники",
            price = 5000,
            description = "Для прослушивания музыки"
        ),
        Product(
            id = 4,
            name = "Планшет",
            price = 25000,
            description = "Для чтения и просмотра видео"
        )
    )

    // Returns the product or null if there is no such id
    fun findById(id: Int): Product? {
        return products.find { it.id == id }
    }
}

