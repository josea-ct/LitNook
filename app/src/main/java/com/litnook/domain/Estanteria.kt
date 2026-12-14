package com.litnook.domain

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "estanteria")
data class Estanteria (
    @PrimaryKey(autoGenerate = true)
    val idEstanteria: Int = 0,
    val nombre: String,
    val colorIcono: String  // placeholder
)