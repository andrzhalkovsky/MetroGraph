import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.geometry.Insets;
import javafx.scene.layout.HBox;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Графическое приложение для построения маршрутов
 * по метрополитену Санкт-Петербурга.
 * Позволяет выбирать станции отправления и назначения,
 * находить кратчайший маршрут и отображать его характеристики.
 */
public class MetroApp extends Application {

    /**
     * Создаёт и отображает графический интерфейс приложения.
     * Настраивает элементы управления, загружает станции метро
     * и обрабатывает действия пользователя при поиске маршрута.
     *
     * @param stage главное окно приложения
     */
    private static final Logger logger = LogManager.getLogger(MetroApp.class);
    @Override
    public void start(Stage stage) {
        logger.info("Запуск приложения метро");

        Label title = new Label("Метро Санкт-Петербурга");
        title.getStyleClass().add("title");

        MetroGraph graph = MetroData.createGraph();

        logger.info("Граф метро загружен. Количество станций: {}",
            graph.getStations().size());

        logger.info("Проверка симметричности графа: {}",
            graph.isSymmetric());

        ComboBox<String> startStation = new ComboBox<>();
        ComboBox<String> endStation = new ComboBox<>();

        startStation.setMaxWidth(Double.MAX_VALUE);
        endStation.setMaxWidth(Double.MAX_VALUE);

        Button searchButton = new Button("Найти маршрут");
        Button resetButton = new Button("Сбросить");

        resetButton.getStyleClass().add("secondary");

        TextArea resultArea = new TextArea();

        resultArea.setPrefHeight(180);
        VBox.setVgrow(resultArea, Priority.ALWAYS);

        resultArea.setEditable(false);
        resultArea.setWrapText(true);
        resultArea.setPromptText("Здесь появится найденный маршрут...");

        searchButton.setOnAction(event -> {

            String startName = startStation.getValue();
            String endName = endStation.getValue();

            if (startName == null || endName == null) {
                resultArea.setText("Выберите обе станции!");
                logger.warn("Попытка поиска маршрута без выбора обеих станций");
                return;
            }

            logger.info("Поиск маршрута: {} -> {}", startName, endName);

            Station start = findStationByName(graph, startName);
            Station end = findStationByName(graph, endName);

            RouteResult result = Dijkstra.findShortestPath(
                graph, start.getId()
            );

            RouteInfo route = Dijkstra.buildRouteInfo(
                graph, result, end.getId()
            );

            if (route.getStations().length == 0) {
                resultArea.setText("Маршрут не найден.");
                logger.warn("Маршрут не найден: {} -> {}", startName, endName);
                return;
            }

            logger.info(
                "Маршрут найден. Время: {} мин., пересадок: {}",
                route.getTotalTime(),
                route.getTransferCount()
            );

            StringBuilder output = new StringBuilder();

            output.append("Маршрут:\n\n");

            for (Station station : route.getStations()) {
                output.append(station.getName())
                    .append(" (")
                    .append(station.getLine())
                        .append(")\n");
            }

            output.append("\nВремя в пути: ")
                .append(route.getTotalTime())
                .append(" мин.");

            output.append("\nКоличество пересадок: ")
                .append(route.getTransferCount());

            resultArea.setText(output.toString());
        });

        resetButton.setOnAction(event -> {
            logger.debug("Форма поиска сброшена");
            startStation.setValue(null);
            endStation.setValue(null);
            resultArea.clear();
        });

        HBox buttons = new HBox(10, searchButton, resetButton);

        for (Station station : graph.getStations()) {
            startStation.getItems().add(station.getName());
            endStation.getItems().add(station.getName());
        }

        VBox root = new VBox(15);
        root.setPadding(new Insets(25));
        root.setFillWidth(true);
        root.getChildren().addAll(
            title,
            new Label("Станция отправления:"),
            startStation,
            new Label("Станция назначения:"),
            endStation,
            buttons,
            resultArea
        );

        Scene scene = new Scene(root, 800, 600);

        scene.getStylesheets().add(
            getClass().getResource("/css/style.css").toExternalForm()
        );

        stage.setTitle("Метро Санкт-Петербурга");
        stage.setMinWidth(700);
        stage.setMinHeight(500);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Запускает JavaFX-приложение.
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Находит станцию по её названию в графе метрополитена.
     *
     * @param graph граф метрополитена
     * @param name название искомой станции
     * @return найденная станция или null, если станция не найдена
     */
    private Station findStationByName(MetroGraph graph, String name) {

        for (Station station : graph.getStations()) {
            if (station.getName().equals(name)) {
                return station;
            }
        }

        return null;
    }
}