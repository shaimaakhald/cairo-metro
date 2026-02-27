package domain.model

 sealed class RouteResult {


     data class success(
         val station: List<station>,
         val fare: Int,
         val time: Int
     ) : RouteResult()

     data class Error(val massage: String) : RouteResult()
}