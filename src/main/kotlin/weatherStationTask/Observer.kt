package weatherStationTask

// --- The Observers ---
interface Observer {
    fun update(data: WeatherData)
}