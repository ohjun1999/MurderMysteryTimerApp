package com.example.murdermysterytimerapp.data.model

import java.util.UUID

data class Phase(
    val id: String = UUID.randomUUID().toString(),
    val name: String = "",
    val durationSeconds: Int = 300,
    val audioUri: String? = null
)
