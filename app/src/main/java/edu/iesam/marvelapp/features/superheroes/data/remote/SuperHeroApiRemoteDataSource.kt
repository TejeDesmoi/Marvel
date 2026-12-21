package edu.iesam.marvelapp.features.superheroes.data.remote

import edu.iesam.marvelapp.core.remote.ApiClient
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero

class SuperHeroApiRemoteDataSource (
    private val superHeroApiService: SuperHeroApiService = ApiClient.create(SuperHeroApiService::class.java)
){

    suspend fun getSuperHeroes(): Result<List<SuperHero>> {
        return ApiClient.safeApiCall {
            superHeroApiService.getSuperHeroes().map {
                it.toDomain()
            }
        }
    }
}