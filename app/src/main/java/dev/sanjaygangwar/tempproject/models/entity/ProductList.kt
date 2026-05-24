package dev.sanjaygangwar.tempproject.models.entity

import androidx.room.Entity

@Entity
data class ProductList(
    val products : ArrayList<Products>
)
