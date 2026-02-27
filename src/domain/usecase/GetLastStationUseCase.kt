package domain.usecase

import domain.model.Metrolins
import domain.repo.Metrorepositry
import javax.sound.sampled.Line

class GetLastStationUseCase(val repo : Metrorepositry) {
    operator fun invoke(line: Metrolins): String{
        return repo.getstations()
            .filter { it.line == line }
            .maxBy { it.order }
            .name
    }
}