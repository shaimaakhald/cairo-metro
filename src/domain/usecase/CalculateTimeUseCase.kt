package domain.usecase

import domain.model.station
import domain.repo.Metrorepositry

class CalculateTimeUseCase(val repo: Metrorepositry){

    operator fun invoke(count: Int) = count * repo.gettraveltime()
}