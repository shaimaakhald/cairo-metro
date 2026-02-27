package domain.usecase

import domain.model.station

class GetDirectionUseCase(
    private val getFirstStationUseCase: GetFirstStationUseCase,
    private val getLastStationUseCase: GetLastStationUseCase
) {

    operator fun invoke(
        current: station,
        next: station,
    ): String{
        val first = getFirstStationUseCase.execute(current.line)
        val last = getLastStationUseCase(current.line)
        if (next.order > current.order){
            return last
        }else{
            return first
        }
    }
}