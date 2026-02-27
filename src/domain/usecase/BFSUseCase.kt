package domain.usecase

import domain.model.Metrolins
import domain.model.station
import java.util.LinkedList
import java.util.Queue

class BFSUseCase {
    operator fun invoke(start: station, end: station, stations: List<station>): List<station>? {

        if (start == end) return listOf(start)

        val queue: Queue<station> = LinkedList()
        val visited = mutableSetOf<station>()
        val parent = mutableMapOf<station, station?>()

        queue.add(start)
        visited.add(start)
        parent[start] = null

        val stationByLine = stations.groupBy { it.line }
        val stationByName = stations.groupBy { it.name }

        while (queue.isNotEmpty()) {
            val current = queue.poll()
            if (current == end) {
                return buildpath(end ,parent)

            }
            val neighbours = getNeighbors(current, stationByLine, stationByName )
            for (neighbour in neighbours) {
                if (neighbour !in visited) {
                    visited.add(neighbour)
                    queue.add(neighbour)
                    parent[neighbour] = current
                }
            }
        }
        return null
    }

private fun getNeighbors(
    station: station,
    stationByLine: Map<Metrolins, List<station>>,
    stationByName: Map<String, List<station>>,
): List<station>{

    val sameLine = stationByLine[station.line]
        ?.filter{
            it.order == station.order +1 ||
            it.order == station.order - 1
        }?:emptyList()

    val transfers = if (station.istransfer){
        stationByName[station.name]?.filter { it.line != station.line } ?: emptyList()

    } else{
        emptyList<station>()
    }
   return sameLine + transfers
}

    private fun buildpath (
        end: station,
        parent: Map<station, station?>
    ): List<station>{
        val path = mutableListOf<station>()
        var current : station? = end

        while (current != null) {
            path.add(current)
            current = parent[current]
        }

        return path.reversed()
    }
}


