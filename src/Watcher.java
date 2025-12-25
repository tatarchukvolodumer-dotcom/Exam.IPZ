public class Watcher implements Observer {
    private final String name;

    public Watcher(String name) {
        this.name = name;
    }

    @Override
    public void see(String state) {
        System.out.println(name + ": " + state);
    }
}