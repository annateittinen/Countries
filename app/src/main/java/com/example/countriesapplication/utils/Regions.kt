package com.example.countriesapplication.utils


/**
 * Top five top-level geographic regions to use in endpoints:
 * https://jsonmock.hackerrank.com/api/countries?region=Asia
 * https://jsonmock.hackerrank.com/api/countries?region=Europe
 * https://jsonmock.hackerrank.com/api/countries?region=Africa
 * https://jsonmock.hackerrank.com/api/countries?region=Americas
 * https://jsonmock.hackerrank.com/api/countries?region=Oceania
 * https://jsonmock.hackerrank.com/api/countries?region=Polar
 */

sealed class Region(val name: String) {
    class RegionAsia : Region(name = "Asia")
    class RegionEurope: Region(name = "Europe")
    class RegionAfrica: Region(name = "Africa")
    class RegionAmerica: Region(name = "Americas")
    class RegionOceania: Region(name = "Oceania")
    class RegionPolar: Region(name = "Polar")
}


object Regions {
    val allRegions: List<Region> =
        listOf(Region.RegionAsia(), Region.RegionEurope(),
            Region.RegionAfrica(), Region.RegionAmerica(), Region.RegionOceania(),
            Region.RegionPolar()
        )
}