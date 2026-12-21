package edu.iesam.marvelapp.core.remote

import edu.iesam.marvelapp.core.domain.ErrorApp
import kotlinx.coroutines.CancellationException
import okio.IOException
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {

    private const val BASE_URL = "https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/"

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    fun <T> create(service: Class<T>): T = retrofit.create(service)

    suspend fun <T> safeApiCall(apiCall: suspend () -> T): Result<T> =
        try {
            Result.success(apiCall())
        }catch (e: CancellationException){
            throw e
        } catch (e: IOException){
            Result.failure(ErrorApp.Internet)
        } catch (e: Exception){
            Result.failure(ErrorApp.Unknown)
        }


}