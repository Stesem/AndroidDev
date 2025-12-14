package com.example.myapplication

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CharacterRepository(
    private val characterDao: CharacterDao,
    private val requester: Requester
) {
    fun getAllCharacters(): Flow<List<Character>> {
        return characterDao.getAllCharacters().map { entities ->
            entities.map { entity ->
                Character(
                    id = entity.id,
                    name = entity.name,
                    status = entity.status,
                    species = entity.species,
                    image = entity.image
                )
            }
        }
    }

    suspend fun refreshData() {
        try {
            val response = requester.getData()
            val entities = response.results.map { character ->
                CharacterEntity(
                    id = character.id,
                    name = character.name,
                    status = character.status,
                    species = character.species,
                    image = character.image
                )
            }
            characterDao.deleteAll()
            characterDao.insertAll(entities)
            println("Данные сохранены в БД: ${entities.size} персонажей")
        } catch (e: Exception) {
            println("Ошибка при обновлении данных: ${e.message}")
            throw e
        }
    }
}