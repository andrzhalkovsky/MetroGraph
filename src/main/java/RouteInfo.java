/**
 * Хранит информацию о построенном маршруте метро.
 * Содержит последовательность станций, общее время в пути
 * и количество пересадок.
 */
public class RouteInfo {

    private Station[] stations;
    private int totalTime;
    private int transferCount;

    /**
     * Создаёт объект с информацией о маршруте.
     *
     * @param stations массив станций маршрута
     * @param totalTime общее время в пути в минутах
     * @param transferCount количество пересадок
     */
    public RouteInfo(Station[] stations, int totalTime, int transferCount) {
        this.stations = stations.clone();
        this.totalTime = totalTime;
        this.transferCount = transferCount;
    }

    /**
     * Возвращает копию массива станций маршрута.
     *
     * @return массив станций маршрута
     */
    public Station[] getStations() {
        return stations.clone();
    }

    /**
     * Возвращает общее время поездки.
     *
     * @return время в пути в минутах
     */
    public int getTotalTime() {
        return totalTime;
    }

    /**
     * Возвращает количество пересадок на маршруте.
     *
     * @return количество пересадок
     */
    public int getTransferCount() {
        return transferCount;
    }
}