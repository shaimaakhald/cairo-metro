package domain.usecase

import domain.model.Metrolins
import domain.repo.Metrorepositry

class GetFirstStationUseCase (val repo : Metrorepositry) {

    fun execute(line:Metrolins): String{
        return repo.getstations()
            .filter { it.line == line }
            .minBy { it.order }
            .name
    }
}