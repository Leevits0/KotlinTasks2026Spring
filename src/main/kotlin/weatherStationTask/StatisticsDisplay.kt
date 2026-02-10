package weatherStationTask

class StatisticsDisplay : Observer {

    private val temperatures = mutableListOf<Float>()

    override fun update(data: WeatherData){
        temperatures.add(data.temperature)
        display()
    }


    fun display() {
        val averageTemp = temperatures.average()
        println("StatisticsDisplay: Avg temperature: $averageTemp Celcius")
    }
}