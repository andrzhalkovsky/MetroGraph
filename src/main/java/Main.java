public class Main {

    public static void main(String[] args) {

        MetroGraph graph = MetroData.createGraph();

        // Находим ID начальной и конечной станций
        int startId = MetroData.findStationId(
            graph, "Девяткино", "Красная"
        );

        int endId = MetroData.findStationId(
            graph, "Академическая", "Красная"
        );

        // Ищем кратчайший маршрут
        RouteResult result = Dijkstra.findShortestPath(graph, startId);

        // Получаем информацию о маршруте
        RouteInfo route = Dijkstra.buildRouteInfo(graph, result, endId);

        // Выводим результат
        System.out.println("\nМаршрут:");

        for (Station station : route.getStations()) {
            System.out.println(station.getName() + " (" + station.getLine() + ")");
        }

        System.out.println("\nВремя в пути: " + route.getTotalTime() + " мин.");
        System.out.println("Количество пересадок: " + route.getTransferCount());
    }
}