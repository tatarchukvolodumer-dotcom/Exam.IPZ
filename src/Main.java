public class Main {
    public static void main(String[] args) {
        String HEAVY_RAIN = "Heavy Rain";
        String SUN_RAY = "Sun Ray";

        Weather weather = new Weather(HEAVY_RAIN);

        Watcher john = new Watcher("John");
        Watcher gary = new Watcher("Gary");

        Proxy proxyJohn = new Proxy(weather, john, 2000);
        Proxy proxyGary = new Proxy(weather, gary, 2000);

        weather.addObserver(proxyJohn);
        weather.addObserver(proxyGary);

        weather.setState(SUN_RAY);

        weather.removeObserver(proxyGary);

        weather.setState(HEAVY_RAIN);
    }
}