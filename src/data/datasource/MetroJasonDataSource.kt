package data.datasource

import com.google.gson.Gson
import data.model.MetroDto
import java.io.File

class MetroJasonDataSource(private val path: String) : MetroDataSource {

    private val gson = Gson()

    private val dto by lazy {
        gson.fromJson(File(path).readText(), MetroDto::class.java)
    }

    override fun loadStation()= dto.stations

    override fun getTravelTime()= dto.travel_time_between_stations_minutes
}