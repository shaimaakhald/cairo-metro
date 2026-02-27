package data.model

import domain.model.Metrolins

data class StationDto(
    val id :Int,
    val name :String,
    val order: Int,
    val line: String,
    val istransfer: Boolean,
    val transferlines: List<String>

)