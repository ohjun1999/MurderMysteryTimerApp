package com.example.murdermysterytimerapp.data.model

import java.util.UUID

data class Scenario(
    val id: String = UUID.randomUUID().toString(),
    val name: String = "",
    val phases: List<Phase> = emptyList()
)
