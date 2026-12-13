import java.util.Arrays;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Реализует алгоритм Дейкстры для поиска кратчайшего маршрута
 * между станциями метрополитена.
 * Также содержит методы для восстановления маршрута,
 * подсчёта пересадок и вычисления общего времени поездки.
 */
public class Dijkstra {

    private static final int INFINITY = 999999;
    private static final Logger logger = LogManager.getLogger(Dijkstra.class);

    /**
     * Находит кратчайшие пути от начальной станции до всех
     * остальных станций графа с помощью алгоритма Дейкстры.
     *
     * @param graph граф метрополитена
     * @param startId идентификатор начальной станции
     * @return объект с массивами расстояний и предыдущих станций
     * @throws IllegalArgumentException если станция с указанным
     * идентификатором не найдена
     */
    public static RouteResult findShortestPath(MetroGraph graph, int startId) {
        int startIndex = graph.getStationIndexById(startId);

        if (startIndex == -1) {
            logger.error("Не удалось найти начальную станцию с ID: {}", startId);
            throw new IllegalArgumentException("Invalid station ID");
        }

        int stationCount = graph.getStations().size();

        int[] distances = new int[stationCount];
        int[] previous = new int[stationCount];
        boolean[] visited = new boolean[stationCount];

        Arrays.fill(distances, INFINITY);
        Arrays.fill(previous, -1);
        distances[startIndex] = 0;

        while (true) {
            int minDistance = INFINITY;
            int nextStation = -1;

            for (int i = 0; i < stationCount; i++) {
                if (!visited[i] && distances[i] < minDistance) {
                    minDistance = distances[i];
                    nextStation = i;
                }
            }

            if (nextStation == -1) {
                break;
            }

            visited[nextStation] = true;

            for (Edge edge : graph.getEdges(nextStation)) {
                int neighborIndex = graph.getStationIndexById(edge.getDestination().getId());
                int travelTime = edge.getTravelTime();

                int newTime = distances[nextStation] + travelTime;

                if (!visited[neighborIndex] && newTime < distances[neighborIndex]) {
                    distances[neighborIndex] = newTime;
                    previous[neighborIndex] = nextStation;
                }
            }
        }
        
        return new RouteResult(distances, previous);
    }

    /**
     * Восстанавливает последовательность станций кратчайшего маршрута
     * от начальной станции до указанной конечной станции.
     *
     * @param graph граф метрополитена
     * @param result результат работы алгоритма Дейкстры
     * @param endId идентификатор конечной станции
     * @return массив станций маршрута или пустой массив,
     * если конечная станция недостижима
     * @throws IllegalArgumentException если конечная станция не найдена
     */
    public static Station[] getPath(MetroGraph graph, RouteResult result, int endId) {
        int endIndex = graph.getStationIndexById(endId);

        if (endIndex == -1) {
            throw new IllegalArgumentException("Invalid station ID");
        }

        int[] distances = result.getDistances();
        int[] previous = result.getPrevious();
        int stationCount = previous.length;

        int currentStation = endIndex;
        int count = 0;
        Station[] path = new Station[stationCount];

        if (distances[currentStation] == INFINITY) {
            return new Station[0];
        }

        while (currentStation != -1) {
            path[count] = graph.getStation(currentStation);
            count = count + 1;
            currentStation = previous[currentStation];
        }

        path = Arrays.copyOf(path, count);

        reverseArray(path, count);

        return path;
    }

    /**
     * Изменяет порядок элементов массива на обратный.
     *
     * @param array массив станций
     * @param count количество элементов массива,
     * участвующих в изменении порядка
     */
    public static void reverseArray(Station[] array, int count) {
        for (int i = 0; i < count / 2; i++) {
            Station temp = array[i];
            array[i] = array[count - 1 - i];
            array[count - 1 - i] = temp;
        }
    }

    /**
     * Подсчитывает количество пересадок в маршруте.
     * Пересадкой считается переход между станциями,
     * связь между которыми имеет тип TRANSFER.
     *
     * @param graph граф метрополитена
     * @param path массив станций построенного маршрута
     * @return количество пересадок
     */
    public static int countTransfers(MetroGraph graph, Station[] path) {
        int count = 0;

        for (int i = 1; i < path.length; i++) {
            Edge edge = graph.getEdge(path[i - 1].getId(), path[i].getId());

            if (edge.getType() == EdgeType.TRANSFER) {
                count++;
            }
        }

        return count;
    }

    /**
     * Вычисляет общее время перемещения по маршруту.
     *
     * @param graph граф метрополитена
     * @param path массив станций построенного маршрута
     * @return общее время поездки в минутах
     */
    public static int calculateTotalTime(MetroGraph graph, Station[] path) {
        int totalTime = 0;

        for (int i = 1; i < path.length; i++) {
            Edge edge = graph.getEdge(path[i - 1].getId(), path[i].getId());

            totalTime += edge.getTravelTime();
        }

        return totalTime;
    }


    /**
     * Формирует полную информацию о маршруте.
     * Восстанавливает последовательность станций,
     * вычисляет общее время поездки и количество пересадок.
     *
     * @param graph граф метрополитена
     * @param result результат работы алгоритма Дейкстры
     * @param endId идентификатор конечной станции
     * @return объект с полной информацией о маршруте
     */
    public static RouteInfo buildRouteInfo(MetroGraph graph, RouteResult result, int endId) {
        Station[] path = getPath(graph, result, endId);
        int totalTime = calculateTotalTime(graph, path);
        int transferCount = countTransfers(graph, path);

        return new RouteInfo(path, totalTime, transferCount);
    }
}