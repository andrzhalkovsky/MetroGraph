/**
 * Представляет связь между станциями метрополитена.
 * Содержит станцию назначения, время перемещения и тип связи.
 */
public class Edge {

    private Station destination;
    private int travelTime;
    private EdgeType type;

    /**
     * Создаёт новую связь между станциями.
     *
     * @param destination станция назначения
     * @param travelTime время перемещения в минутах
     * @param type тип связи между станциями
     */
    public Edge(Station destination, int travelTime, EdgeType type) {
        this.destination = destination;
        this.travelTime = travelTime;
        this.type = type;
    }

    /**
     * Возвращает станцию назначения.
     *
     * @return станция назначения
     */
    public Station getDestination() {
        return destination;
    }

    /**
     * Возвращает время перемещения между станциями.
     *
     * @return время перемещения в минутах
     */
    public int getTravelTime() {
        return travelTime;
    }


    /**
     * Возвращает тип связи между станциями.
     *
     * @return тип связи
     */
    public EdgeType getType() {
        return type;
    }
}