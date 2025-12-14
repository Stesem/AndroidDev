package com.example.myapplication

sealed class RecyclerData {
    data class Title(val text: String) : RecyclerData()
    data class CharacterItem(val character: Character) : RecyclerData()
}