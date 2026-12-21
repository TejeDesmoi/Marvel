package edu.iesam.marvelapp.features.superheroes.domain

interface SuperHeroRepository {
    suspend fun getAll(): Result<List<SuperHero>>
    fun save(superheroes: List<SuperHero>)
    fun findById(id: String): SuperHero?
    fun deleteAll()
    fun deleteById(id: String)
    fun update(superHero: SuperHero)
}