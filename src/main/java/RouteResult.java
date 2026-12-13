import java.util.Arrays;

/**
 * Хранит результат выполнения алгоритма поиска кратчайшего пути.
 * Содержит массивы расстояний до станций и предыдущих станций
 * для восстановления маршрута.
 */
public class RouteResult {
    
    private int[] distances;
    private int[] previous;

    /**
     * Создаёт объект с результатами поиска кратчайших путей.
     *
     * @param distances массив кратчайших расстояний до станций
     * @param previous массив индексов предыдущих станций
     */
    public RouteResult(int[] distances, int[] previous) {
        this.distances = distances;
        this.previous = previous;
    }

    /**
     * Возвращает копию массива кратчайших расстояний.
     *
     * @return массив расстояний до станций
     */
    public int[] getDistances() {
        return Arrays.copyOf(distances, distances.length);
    }

    /**
     * Возвращает копию массива предыдущих станций.
     *
     * @return массив индексов предыдущих станций
     */
    public int[] getPrevious() {
        return Arrays.copyOf(previous, previous.length);
    }

}
