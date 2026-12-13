/**
 * Содержит данные для создания графа метрополитена Санкт-Петербурга.
 * Создаёт станции, связи между ними и пересадочные переходы.
 */
public class MetroData {

    private static int nextStationId = 1000;

    /**
     * Создаёт и заполняет граф метрополитена Санкт-Петербурга.
     * Добавляет станции шести линий, время перемещения между ними
     * и пересадочные связи.
     *
     * @return полностью сформированный граф метрополитена
     */
    public static MetroGraph createGraph() {
        MetroGraph graph = new MetroGraph();

        String[] redLine = {
            "Девяткино",
            "Гражданский проспект",
            "Академическая",
            "Политехническая",
            "Площадь Мужества",
            "Лесная",
            "Выборгская",
            "Площадь Ленина",
            "Чернышевская",
            "Площадь Восстания",
            "Владимирская",
            "Пушкинская",
            "Технологический институт-1",
            "Балтийская",
            "Нарвская",
            "Кировский завод",
            "Автово",
            "Ленинский проспект",
            "Проспект Ветеранов"
        };

        int[] redLineTimes = {4, 4, 2, 2, 3, 3, 3, 3, 3, 2, 2, 2, 2, 3, 4, 2, 3, 2};

        addLine(graph, redLine, redLineTimes, "Красная");

        String[] blueLine = {
            "Парнас",
            "Проспект Просвещения",
            "Озерки",
            "Удельная",
            "Пионерская",
            "Чёрная речка",
            "Петроградская",
            "Горьковская",
            "Невский проспект",
            "Сенная площадь",
            "Технологический институт-2",
            "Фрунзенская",
            "Московские ворота",
            "Электросила",
            "Парк Победы",
            "Московская",
            "Звёздная",
            "Купчино"
        };

        int[] blueLineTimes = {3, 2, 3, 3, 3, 4, 2, 4, 2, 2, 4, 4, 2, 4, 4, 5, 3};

        addLine(graph, blueLine, blueLineTimes, "Синяя");

        String[] greenLine = {
            "Беговая",
            "Зенит",
            "Приморская",
            "Василеостровская",
            "Гостиный двор",
            "Маяковская",
            "Площадь Александра Невского-1",
            "Елизаровская",
            "Ломоносовская",
            "Пролетарская",
            "Обухово",
            "Рыбацкое"
        };

        int[] greenLineTimes = {4, 4, 4, 4, 3, 3, 4, 3, 4, 3, 4};

        addLine(graph, greenLine, greenLineTimes, "Зелёная");

        String[] orangeLine = {
            "Горный институт",
            "Спасская",
            "Достоевская",
            "Лиговский проспект",
            "Площадь Александра Невского-2",
            "Новочеркасская",
            "Ладожская",
            "Проспект Большевиков",
            "Улица Дыбенко"
        };

        int[] orangeLineTimes = {6, 4, 2, 2, 3, 3, 3, 3};

        addLine(graph, orangeLine, orangeLineTimes, "Оранжевая");

        String[] purpleLine = {
            "Комендантский проспект",
            "Старая Деревня",
            "Крестовский остров",
            "Чкаловская",
            "Спортивная",
            "Адмиралтейская",
            "Садовая",
            "Звенигородская",
            "Обводный канал",
            "Волковская",
            "Бухарестская",
            "Международная",
            "Проспект Славы",
            "Дунайская",
            "Шушары"
        };

        int[] purpleLineTimes = {4, 3, 3, 2, 3, 2, 3, 3, 3, 3, 3, 2, 3, 3};

        addLine(graph, purpleLine, purpleLineTimes, "Фиолетовая");

        String[] brownLine = {
            "Путиловская",
            "Юго-Западная"
        };

        int[] brownLineTimes = {3};

        addLine(graph, brownLine, brownLineTimes, "Коричневая");


        addTransfer(graph,
            "Площадь Восстания", "Красная",
            "Маяковская", "Зелёная", 3, 3);

        addTransfer(graph,
            "Владимирская", "Красная",
            "Достоевская", "Оранжевая", 3, 3);

        addTransfer(graph,
            "Пушкинская", "Красная",
            "Звенигородская", "Фиолетовая", 3, 3);

        addTransfer(graph,
            "Технологический институт-1", "Красная",
            "Технологический институт-2", "Синяя", 2, 1);

        addTransfer(graph,
            "Невский проспект", "Синяя",
            "Гостиный двор", "Зелёная", 4, 4);

        addTransfer(graph,
            "Сенная площадь", "Синяя",
            "Спасская", "Оранжевая", 4, 4);

        addTransfer(graph,
            "Сенная площадь", "Синяя",
            "Садовая", "Фиолетовая", 4, 4);

        addTransfer(graph,
            "Спасская", "Оранжевая",
            "Садовая", "Фиолетовая", 3, 3);

        addTransfer(graph,
            "Площадь Александра Невского-1", "Зелёная",
            "Площадь Александра Невского-2", "Оранжевая", 2, 2);

        addTransfer(graph,
            "Кировский завод", "Красная",
            "Путиловская", "Коричневая", 3, 3);


        System.out.println("Количество станций: " + graph.getStations().size());
        System.out.println("Симметричность графа: " + graph.isSymmetric());

        return graph;
    }

    /**
     * Добавляет линию метро в граф.
     * Создаёт станции и соединяет соседние станции
     * с учётом времени перемещения между ними.
     *
     * @param graph граф метрополитена
     * @param stationNames массив названий станций линии
     * @param travelTimes массив времён перемещения между соседними станциями
     * @param lineName название линии метро
     * @throws IllegalArgumentException если количество времён
     * не соответствует количеству перегонов
     */
    public static void addLine(
        MetroGraph graph,
        String[] stationNames,
        int[] travelTimes,
        String lineName
    ) {

        if (travelTimes.length != stationNames.length - 1) {
            throw new IllegalArgumentException(
                "Количество времён перегонов не соответствует количеству станций"
            );
        }

        int previousId = -1;

        for (int i = 0; i < stationNames.length; i++) {

            int id = nextStationId++;

            Station station = new Station(id, stationNames[i], lineName);
            graph.addStation(station);

            if (previousId != -1) {
                graph.addEdge(
                    previousId,
                    id,
                    travelTimes[i - 1],
                    EdgeType.RIDE
                );
            }

            previousId = id;
        }
    }

    /**
     * Находит идентификатор станции по её названию и названию линии.
     *
     * @param graph граф метрополитена
     * @param stationName название искомой станции
     * @param lineName название линии метро
     * @return идентификатор найденной станции
     * @throws IllegalArgumentException если станция не найдена
     */
    public static int findStationId(
        MetroGraph graph,
        String stationName,
        String lineName
    ) {

        for (Station station : graph.getStations()) {

            if (station.getName().equals(stationName)
                    && station.getLine().equals(lineName)) {

                return station.getId();
            }
        }

        throw new IllegalArgumentException("Station not found");
    }

    /**
     * Создаёт пересадку между двумя станциями разных линий.
     * Добавляет двустороннюю связь с возможностью указать
     * разное время перехода в каждом направлении.
     *
     * @param graph граф метрополитена
     * @param firstStation название первой станции
     * @param firstLine название линии первой станции
     * @param secondStation название второй станции
     * @param secondLine название линии второй станции
     * @param forwardTime время перехода от первой станции ко второй
     * @param backwardTime время перехода в обратном направлении
     */
    public static void addTransfer(
        MetroGraph graph,
        String firstStation,
        String firstLine,
        String secondStation,
        String secondLine,
        int forwardTime,
        int backwardTime
    ) {

        int firstId = findStationId(graph, firstStation, firstLine);
        int secondId = findStationId(graph, secondStation, secondLine);

        graph.addEdge(
            firstId,
            secondId,
            forwardTime,
            backwardTime,
            EdgeType.TRANSFER
        );
    }
}