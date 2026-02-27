package data.datasource

import data.model.StationDto

interface MetroDataSource {

    fun loadStation(): List<StationDto>
    fun getTravelTime(): Int
}