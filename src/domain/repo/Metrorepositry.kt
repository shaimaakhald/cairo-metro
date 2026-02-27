package domain.repo

import domain.model.station

interface Metrorepositry {

    fun getstations () : List<station>

    fun gettraveltime () : Int
}