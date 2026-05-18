package com.palmah.composeweatherapp.data.helpers

import com.palmah.composeweatherapp.domain.model.Place
import com.palmah.composeweatherapp.domain.model.Weather

object CitiesWeatherHelper {
    fun getDefaultWeatherForCities(): List<Weather> {
        val usPlaces = listOf(Place("New York", "USA"), Place("Los Angeles", "USA"), Place("Chicago", "USA"),
            Place("Houston", "USA"), Place("Phoenix", "USA"), Place("Philadelphia", "USA"),
            Place("San Antonio", "USA"), Place("San Diego", "USA"), Place("Dallas", "USA"),
            Place("San Jose", "USA"), Place("Austin", "USA"), Place("Jacksonville", "USA"),
            Place("Fort Worth", "USA"), Place("Columbus", "USA"), Place("Charlotte", "USA"),
            Place("San Francisco", "USA"), Place("Indianapolis", "USA"), Place("Seattle", "USA"),
            Place("Denver", "USA"), Place("Washington", "USA"))

        val indianPlaces = listOf(Place("Mumbai", "India"), Place("Delhi", "India"), Place("Bangalore", "India"),
            Place("Hyderabad", "India"), Place("Ahmedabad", "India"), Place("Chennai", "India"),
            Place("Kolkata", "India"), Place("Surat", "India"), Place("Pune", "India"),
            Place("Jaipur", "India"), Place("Lucknow", "India"), Place("Kanpur", "India"),
            Place("Nagpur", "India"), Place("Indore", "India"), Place("Thane", "India"),
            Place("Bhopal", "India"), Place("Visakhapatnam", "India"), Place("Pimpri-Chinchwad", "India"),
            Place("Patna", "India"), Place("Vadodara", "India"))


        val places = usPlaces + indianPlaces
        //val filteredPlaces = places.shuffled().subList(0,20)
        val filteredPlaces = places.shuffled()

        return filteredPlaces.map { place ->
            Weather(place, place.city, -1.0, "N/A", -1.0)
        }
    }
}