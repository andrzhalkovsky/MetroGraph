import java.util.ArrayList;

/**
 * Представляет граф метрополитена.
 * Хранит список станций и список смежности,
 * содержащий связи между станциями.
 */
public class MetroGraph {
    
    private ArrayList<Station> stations;
    private ArrayList<ArrayList<Edge>> adjacencyList;

    /**
     * Создаёт пустой граф метрополитена.
     */
    public MetroGraph() {
        this.stations = new ArrayList<>();
        this.adjacencyList = new ArrayList<>();
    }

    /**
     * Добавляет новую станцию в граф.
     *
     * @param station станция для добавления
     * @throws IllegalArgumentException если станция равна null
     * или станция с таким идентификатором уже существует
     */
    public void addStation(Station station) {
        if (station == null) {
            throw new IllegalArgumentException("Station cannot be null");
        }

        if (getStationIndexById(station.getId()) != -1) {
            throw new IllegalArgumentException("Station with this ID already exists");
        }

        stations.add(station);
        adjacencyList.add(new ArrayList<Edge>());
    }

    /**
     * Добавляет двустороннюю связь между двумя станциями
     * с одинаковым временем перемещения в обоих направлениях.
     *
     * @param fromId идентификатор начальной станции
     * @param toId идентификатор конечной станции
     * @param travelTime время перемещения в минутах
     * @param type тип связи между станциями
     */
    public void addEdge(int fromId, int toId, int travelTime, EdgeType type) {
        addEdge(fromId, toId, travelTime, travelTime, type);
    }

    /**
     * Добавляет двустороннюю связь между двумя станциями
     * с возможностью указать разное время перемещения
     * для каждого направления.
     *
     * @param fromId идентификатор начальной станции
     * @param toId идентификатор конечной станции
     * @param forwardTime время перемещения от начальной станции к конечной
     * @param backwardTime время перемещения в обратном направлении
     * @param type тип связи между станциями
     * @throws IllegalArgumentException если станции не найдены,
     * станции совпадают, время неположительное, тип равен null
     * или связь уже существует
     */
    public void addEdge(int fromId, int toId, int forwardTime, int backwardTime, EdgeType type) {
        int fromIndex = getStationIndexById(fromId);
        int toIndex = getStationIndexById(toId);

        if (fromIndex == -1 || toIndex == -1) {
            throw new IllegalArgumentException("Station not found");
        }

        if (fromIndex == toIndex) {
            throw new IllegalArgumentException("Cannot connect a station to itself");
        }

        if (forwardTime <= 0 || backwardTime <= 0) {
            throw new IllegalArgumentException("Travel time must be positive");
        }

        if (type == null) {
            throw new IllegalArgumentException("Edge type cannot be null");
        }

        for (Edge edge : adjacencyList.get(fromIndex)) {
            if (edge.getDestination().getId() == toId) {
                throw new IllegalArgumentException("Edge already exists");
            }
        }

        adjacencyList.get(fromIndex).add(
            new Edge(stations.get(toIndex), forwardTime, type)
        );

        adjacencyList.get(toIndex).add(
            new Edge(stations.get(fromIndex), backwardTime, type)
        );
    }

    /**
     * Возвращает список всех станций графа.
     *
     * @return копия списка станций
     */
    public ArrayList<Station> getStations() {
        return new ArrayList<>(stations);
    }

    /**
     * Возвращает список связей для станции по её индексу.
     *
     * @param stationIndex индекс станции в графе
     * @return копия списка связей станции
     * @throws IndexOutOfBoundsException если индекс выходит за границы списка
     */
    public ArrayList<Edge> getEdges(int stationIndex) {
        if (stationIndex < 0 || stationIndex >= stations.size()) {
            throw new IndexOutOfBoundsException("Invalid station index");
        }
        return new ArrayList<Edge>(adjacencyList.get(stationIndex));    
    }

    /**
     * Находит связь между двумя станциями по их идентификаторам.
     *
     * @param fromId идентификатор начальной станции
     * @param toId идентификатор станции назначения
     * @return найденная связь или null, если связь отсутствует
     * @throws IllegalArgumentException если одна из станций не найдена
     */
    public Edge getEdge(int fromId, int toId) {
        int fromIndex = getStationIndexById(fromId);
        int toIndex = getStationIndexById(toId);

        if (fromIndex == -1 || toIndex == -1) {
            throw new IllegalArgumentException("Station not found");
        }

        for (Edge edge : adjacencyList.get(fromIndex)) {
            if (edge.getDestination().getId() == toId) {
                return edge;
            }
        }
        return null;
    }

    /**
     * Находит индекс станции в списке по её идентификатору.
     *
     * @param stationId идентификатор искомой станции
     * @return индекс станции или -1, если станция не найдена
     */
    public int getStationIndexById(int stationId) {
        for (int i = 0; i < this.stations.size(); i++) {
            if (this.stations.get(i).getId() == stationId) {
                return i;
            }
        }
        return -1;       
    }

    /**
     * Возвращает станцию по её индексу в списке.
     *
     * @param index индекс станции
     * @return станция с указанным индексом
     * @throws IndexOutOfBoundsException если индекс выходит за границы списка
     */
    public Station getStation(int index) {
        if (index >= 0 && index < stations.size()) {
            return stations.get(index);
        }
        throw new IndexOutOfBoundsException("Invalid station index");
    }

    /**
     * Проверяет симметричность связей графа.
     * Для каждой связи проверяет наличие обратной связи
     * с тем же типом.
     *
     * @return true, если для каждой связи существует обратная,
     * иначе false
     */
    public boolean isSymmetric() {

        for (int i = 0; i < stations.size(); i++) {

            for (Edge edge : adjacencyList.get(i)) {

                int destinationId = edge.getDestination().getId();
                int destinationIndex = getStationIndexById(destinationId);

                boolean reverseFound = false;

                for (Edge reverseEdge : adjacencyList.get(destinationIndex)) {

                    if (reverseEdge.getDestination().getId() == stations.get(i).getId()
                            && reverseEdge.getType() == edge.getType()) {

                        reverseFound = true;
                        break;
                    }
                }

                if (!reverseFound) {
                    return false;
                }
            }
        }

        return true;
    }
}