package dev.sanjaygangwar.tempproject.models.entity

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity
data class Products(

    @PrimaryKey
    val id:Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String,
    ) : Parcelable

@Parcelize
data class Rating(
    val rate:Double,
    val count:Int,
) : Parcelable