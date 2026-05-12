package com.shelbyg2.cineflix.network

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitClient {
    private var tmdbApiService: TmdbApiService? = null
    private var customStreamingService: CustomStreamingApiService? = null

    fun getTmdbApiService(): TmdbApiService {
        return tmdbApiService ?: createRetrofit(ApiConstants.BASE_URL).create(TmdbApiService::class.java).also {
            tmdbApiService = it
        }
    }

    /**
     * Get Custom Streaming API Service
     * TODO: Add your streaming API base URL to ApiConstants.CUSTOM_API_BASE_URL
     * Example: "https://your-api.com/api/"
     */
    fun getCustomStreamingService(): CustomStreamingApiService {
        return customStreamingService ?: createRetrofit(ApiConstants.CUSTOM_API_BASE_URL).create(CustomStreamingApiService::class.java).also {
            customStreamingService = it
        }
    }

    private fun createRetrofit(baseUrl: String): Retrofit {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val httpClient = OkHttpClient.Builder()
            .addInterceptor(logging)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()

        val moshi = Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()

        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(httpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
    }
}
