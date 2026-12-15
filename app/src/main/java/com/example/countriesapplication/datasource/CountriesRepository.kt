package com.example.countriesapplication.datasource

import android.util.Log
import com.example.countriesapplication.model.CountryDataState
import com.example.countriesapplication.utils.Region
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CountriesRepository @Inject constructor(
    val localRepository: LocalRepository,
    val remoteRepository: RemoteRepository,
) {
    /**
     * Retrieve items from local DB.
     * If there are no items, then fetch from network and save to db.
     *
     */
    suspend fun getAll(
        region: Region,
        dispatcher: CoroutineDispatcher = Dispatchers.IO,
                       page: Int = 1): CountryDataState
        = withContext(dispatcher) {

        /* For now, requirements:
           1. enforce only a maximum of 10 countries per region will be saved and fetched from Room DB.
           2. upon app starting (and in offline mode and when a different region is selected),
                the maximum 10 countries for the region will be displayed.
           2. always fetch from network
         */
        val MAX_TO_SAVE = 10

        // Fetch from local DB.
        val countryDataStateLocalDb = localRepository.getAll(region)
        if (countryDataStateLocalDb is CountryDataState.CountryDataStateSuccess &&
            countryDataStateLocalDb.countries.isNotEmpty() &&
            countryDataStateLocalDb.countries.size > MAX_TO_SAVE) {
            return@withContext countryDataStateLocalDb
        } else {

            // Fetch from network.
            val countryDataStateRemote = remoteRepository.getAll(page = page,
                region = region)
            if (countryDataStateRemote is CountryDataState.CountryDataStateSuccess) {
                if (countryDataStateRemote.countries.isNotEmpty() &&
                    countryDataStateLocalDb.countries.size < MAX_TO_SAVE) {
                    localRepository.saveAll(
                        countries = countryDataStateRemote.countries
                            .filterNotNull()
                            .take(MAX_TO_SAVE) //save only MAX_TO_SAVE
                    )
                }
            }

        Log.d("test1", "result = ${countryDataStateRemote.countries.size} ; ${countryDataStateRemote.countries}")
            return@withContext countryDataStateRemote
        }
    }
}