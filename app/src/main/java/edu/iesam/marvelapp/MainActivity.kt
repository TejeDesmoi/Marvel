package edu.iesam.marvelapp

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import edu.iesam.marvelapp.core.Cache.AppCacheTTL
import edu.iesam.marvelapp.core.Time.LocalAppTime
import edu.iesam.marvelapp.core.domain.ErrorApp
import edu.iesam.marvelapp.core.serialization.GsonJsonSerializer
import edu.iesam.marvelapp.core.serialization.KotlinJsonSerializer
import edu.iesam.marvelapp.features.superheroes.data.SuperHeroDataRepository
import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.data.remote.SuperHeroApiRemoteDataSource
import edu.iesam.marvelapp.features.superheroes.domain.GetSuperHeroUseCase
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import edu.iesam.marvelapp.features.superheroes.presentation.SuperHeroListViewModel
import edu.iesam.marvelapp.features.superheroes.presentation.adapter.SuperHeroAdapter

class MainActivity : AppCompatActivity() {


    private val viewModel: SuperHeroListViewModel by viewModels {
        SuperHeroListViewModel.factory(
            GetSuperHeroUseCase(
                SuperHeroDataRepository(
                    SuperHeroXmlLocalDataSource(
                        this,
                        GsonJsonSerializer.create(),
                        AppCacheTTL(this, LocalAppTime())
                    ),
                    SuperHeroApiRemoteDataSource()
                )
            )
        )
    }

    private val adapterSuperHero = SuperHeroAdapter()
    private lateinit var rvSuperHeroes: RecyclerView

    /**
     * Ciclo de vida: Paso 1 OnCreate
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        Log.d("MainActivity", "OnCreate")
        initView()
        initObserver()
        viewModel.loadSuperHeroes()


    }

    private fun initView() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // RecyclerView
        rvSuperHeroes = findViewById(R.id.superhero_list)
        rvSuperHeroes.layoutManager = LinearLayoutManager(this)
        rvSuperHeroes.adapter = adapterSuperHero
    }

    private fun initObserver() {
        viewModel.uiState.observe(this) { uiState ->
            bind(uiState)
        }
    }

    private fun bind(uiState: SuperHeroListViewModel.UiState) {
        renderLoading(uiState.isLoading)
        renderError(uiState.error)
        uiState.superHeroes?.let { superHeroes ->
            if (superHeroes.isEmpty()) {
                renderEmptySuperHeroList()
            } else {
                renderSuperHeroList(superHeroes)
            }
        }
    }

    private fun renderLoading(isLoading: Boolean) {

    }

    private fun renderError(errorApp: ErrorApp?) {
        errorApp?.let {
            when (it) {
                ErrorApp.Internet -> TODO()
                ErrorApp.LocalData -> TODO()
                ErrorApp.RemoteData -> TODO()
                ErrorApp.Unknown -> TODO()
            }
        }
    }

    private fun renderEmptySuperHeroList() {

    }

    private fun renderSuperHeroList(superHero: List<SuperHero>) {
        this.adapterSuperHero.submitList(superHero)
    }
}