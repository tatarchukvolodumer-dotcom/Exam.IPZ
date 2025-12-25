public class Proxy implements Observer {
    private final Weather weather;
    private final Watcher watcher;
    private final long ttlMs;

    private String cache;
    private long cachedAtMs;

    public Proxy(Weather weather, Watcher watcher, long ttlMs) {
        this.weather = weather;
        this.watcher = watcher;
        this.ttlMs = ttlMs;
    }

    public String getWeather() {
        if (cache != null && (System.currentTimeMillis() - cachedAtMs) < ttlMs) {
            return cache;
        }
        String fresh = weather.getState();
        setCacheAndNotify(fresh);
        return cache;
    }

    @Override
    public void see(String state) {
        setCacheAndNotify(state);
    }

    private void setCacheAndNotify(String state) {
        cache = state;
        cachedAtMs = System.currentTimeMillis();
        if (watcher != null) watcher.see(cache);
    }
}

