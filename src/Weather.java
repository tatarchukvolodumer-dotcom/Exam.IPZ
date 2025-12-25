import java.util.ArrayList;
import java.util.List;

public class Weather {
    private String state;
    private final List<Observer> observers = new ArrayList<>();

    public Weather(String initialState) {
        this.state = initialState;
    }

    public String getState() {
        return state;
    }

    public void setState(String newState) {
        if (newState == null) return;
        if (!newState.equals(state)) {
            state = newState;
            update();
        }
    }

    public void addObserver(Observer observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    private void update() {
        for (Observer o : observers) {
            o.see(state);
        }
    }
}
