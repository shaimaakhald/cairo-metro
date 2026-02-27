package data.repo

import data.datasource.MetroDataSource
import data.mapper.MetroMapper
import domain.model.station
import domain.repo.Metrorepositry

interface MetroRepositoryImpl(private val dataSource: MetroDataSource): Metrorepositry {
    override fun getstations(): List<station> {
       return dataSource.loadStation().map{ MetroMapper.toDomain(it) }

    }

    override fun gettraveltime() = dataSource.getTravelTime()
}