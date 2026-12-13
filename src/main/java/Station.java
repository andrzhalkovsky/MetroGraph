/**
 * Представляет станцию метрополитена.
 * Содержит идентификатор, название станции и название линии.
*/
public class Station {
    
    private int id;
    private String name;
    private String line;

    /**
     * Создаёт новую станцию метро.
     * 
     * @param id уникальный идентификатор станции
     * @param name название станции
     * @param line название линии метро
    */
    public Station(int id, String name, String line) {
        this.id = id;
        this.name = name;
        this.line = line;
    }

    /**
     * Возвращает идентификатор станции.
     * 
     * @return идентификатор станции
     */
    public int getId() {
        return id;
    }

    /**
     * Возвращает название станции.
     * 
     * @return название станции
     */
    public String getName() {
        return name;
    }

    /**
     * Возвращает название линии метро.
     * 
     * @return название линии
     */
    public String getLine() {
        return line;
    }
}