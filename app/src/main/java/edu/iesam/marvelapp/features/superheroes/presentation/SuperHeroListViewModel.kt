package edu.iesam.marvelapp.features.superheroes.presentation

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import edu.iesam.marvelapp.core.Cache.AppCacheTTL
import edu.iesam.marvelapp.core.Time.LocalAppTime
import edu.iesam.marvelapp.core.domain.ErrorApp
import edu.iesam.marvelapp.core.serialization.KotlinJsonSerializer
import edu.iesam.marvelapp.features.superheroes.data.SuperHeroDataRepository
import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.data.remote.SuperHeroApiRemoteDataSource
import edu.iesam.marvelapp.features.superheroes.domain.GetSuperHeroUseCase
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

class SuperHeroListViewModel(
    private val getSuperHeroesUseCase: GetSuperHeroUseCase,
) :
    ViewModel() {

    private val _uiState = MutableLiveData<UiState>()
    val uiState: LiveData<UiState> = _uiState

    fun loadSuperHeroes() {

        viewModelScope.launch {
            //1. Mostramos el loading.
            _uiState.value = UiState(isLoading = true)

            //2. Mostramos datos
            val resultSuperHeroes = getSuperHeroesUseCase.invoke()
            _uiState.value = UiState(
                superHeroes = resultSuperHeroes.getOrNull(),
                error = resultSuperHeroes.exceptionOrNull() as ErrorApp?,
            )
        }
    }

    data class UiState(
        val isLoading: Boolean = false,
        val error: ErrorApp? = null,
        val superHeroes: List<SuperHero>? = null,
        val superHero: SuperHero? = null
    )

    companion object {

        fun factory(
            getSuperHeroesUseCase: GetSuperHeroUseCase,
        ) = viewModelFactory {
            initializer { SuperHeroListViewModel(getSuperHeroesUseCase) }
        }
    }
}