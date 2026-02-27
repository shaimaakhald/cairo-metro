package domain.model

import domain.model.Metrolins

data class station(

    val id :Int,
    val name :String,
    val order: Int,
    val line: Metrolins,
    val istransfer: Boolean,
    val transferlines: List<Metrolins>


)