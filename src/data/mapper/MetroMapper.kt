package data.mapper

import data.model.StationDto
import domain.model.Metrolins
import domain.model.station
import javax.sound.sampled.Line

object MetroMapper {

    fun toDomain (dto: StationDto): station {
        return station(
            id = dto.id,
            name = dto.name,
            order =dto.order,
            line = dto.line.toMetroLine(),
            istransfer = dto.istransfer,
            transferlines = dto.transferlines.map{it.toMetroLine()}
        )

    }

    private fun String. toMetroLine(): Metrolins =
        when(this.trim().uppercase()){
            "FIRST LINE" -> Metrolins.LINE_1
            "SECOND LINE"-> Metrolins.LINE_1
            "THIRD LINE" -> Metrolins.LINE_1
             else -> Metrolins.LINE_0

        }

}