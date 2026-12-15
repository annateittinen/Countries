package com.example.countriesapplication.viewModels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.countriesapplication.datasource.CountriesRepository
import com.example.countriesapplication.model.CountryDataState
import com.example.countriesapplication.utils.Region
import com.example.countriesapplication.utils.Regions
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CountriesViewModel @Inject constructor(
    val countriesRepository: CountriesRepository,
): ViewModel() {

    private val _countryDataState: MutableStateFlow<CountryDataState> = MutableStateFlow(
        CountryDataState.CountryDataStateSuccess())
    val countryDataState: StateFlow<CountryDataState> = _countryDataState.asStateFlow()

    private val _selectedRegion: MutableStateFlow<Region> = MutableStateFlow(Regions.allRegions[0])
    val selectedRegion: StateFlow<Region> = _selectedRegion.asStateFlow()

    init {
        Log.d("test1", "CountriesViewModel init")
        getAll(_selectedRegion.value)
    }

    fun onSelectedRegion(region: Region) {
        getAll(region)
    }


    private fun getAll(
        region: Region = Region.RegionAsia(),
        page: Int = 1,
               ) {

        viewModelScope.launch{

            var countryDataState: CountryDataState = countriesRepository.getAll(
                region,
                page = page,)

            Log.d(
                "test1",
                "CountriesViewModel: called countriesRepository.getAll: region=$region ; countriesFromRepo size=${countryDataState.countries.size} items=${countryDataState.countries}"
            )

            _selectedRegion.update { region }
            _countryDataState.update { countryDataState }
        }
    }
}