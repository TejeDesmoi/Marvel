package edu.iesam.marvelapp.features.superheroes.data

import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.data.remote.SuperHeroApiRemoteDataSource
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import edu.iesam.marvelapp.features.superheroes.domain.SuperHeroRepository

/**
 * Clase encargada de gestionar la feunte de datos: xml, base de datos, API, etc.
 */

class SuperHeroDataRepository(
    private val xmlLocalDataSource: SuperHeroXmlLocalDataSource,
    val apiRemoteDataSource: SuperHeroApiRemoteDataSource
) :
    SuperHeroRepository {

    override suspend fun getAll(): Result<List<SuperHero>> {
        return apiRemoteDataSource.getSuperHeroes()
    }

    override fun save(superheroes: List<SuperHero>) {
        TODO("Not yet implemented")
    }

    override fun findById(id: String): SuperHero? {
        TODO("Not yet implemented")
    }

    override fun deleteAll() {
        TODO("Not yet implemented")
    }

    override fun deleteById(id: String) {
        TODO("Not yet implemented")
    }

    override fun update(superHero: SuperHero) {
        xmlLocalDataSource.save(mockRemoteDataSource.obtainAll())
        xmlLocalDataSource.update(superHero)
    }
}