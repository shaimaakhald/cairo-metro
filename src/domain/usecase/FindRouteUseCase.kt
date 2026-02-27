package domain.usecase

import domain.model.RouteResult
import domain.repo.Metrorepositry

class FindRouteUseCase(
     val repo: Metrorepositry,
     val calculateFareUseCase: CalculateFareUseCase,
     val calculateTimeUseCase: CalculateTimeUseCase,
     val btsUseCase : BFSUseCase
) {

    operator fun invoke(startName: String,endName: String): RouteResult {
        val stations = repo.getstations()

        val start =
            stations.find { it.name.equals(startName.trim(), true) }
                ?:return RouteResult.Error("start station not found")

        val end =
            stations.find { it.name.equals(endName.trim(), true) }
                ?:return RouteResult.Error("end station not found")

        val path = btsUseCase(start, end, stations) ?: return RouteResult.Error("path not found")

        val fare = calculateFareUseCase(path.size)
        val time = calculateTimeUseCase(path.size)

        return RouteResult.success(
            station = stations,
            fare = fare,
            time = time
        )
    }
}