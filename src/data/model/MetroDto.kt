package data.model

import data.model.StationDto

data class  MetroDto(
    val stations: List<StationDto>,
    val travel_time_between_stations_minutes: Int
)