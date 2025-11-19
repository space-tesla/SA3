import java.util.Observable;
import java.util.Observer;

// Observable class (Subject)
class WeatherStation extends Observable {

    private float temperature;
    private float humidity;
    private float pressure;

    // getters
    public float getTemperature() {
        return temperature;
    }

    public float getHumidity() {
        return humidity;
    }

    public float getPressure() {
        return pressure;
    }

    // called when new weather data is updated
    public void measurementsChanged() {
        setChanged();         // mark as data changed
        notifyObservers();    // notify all observers
    }

    // update the measurements
    public void setMeasurements(float t, float h, float p) {
        this.temperature = t;
        this.humidity = h;
        this.pressure = p;
        measurementsChanged();
    }
}

// Observer class
class WeatherDisplay implements Observer {

    @Override
    public void update(Observable o, Object arg) {
        WeatherStation ws = (WeatherStation) o;

        System.out.println("Weather Update:");
        System.out.println("Temperature : " + ws.getTemperature());
        System.out.println("Humidity    : " + ws.getHumidity());
        System.out.println("Pressure    : " + ws.getPressure());
        System.out.println("---------------------------");
    }
}

public class WeatherDemo {
    public static void main(String[] args) {

        WeatherStation station = new WeatherStation();
        WeatherDisplay display = new WeatherDisplay();

        // Register display as observer
        station.addObserver(display);

        // Sample updates
        station.setMeasurements(28.5f, 60f, 1010f);
        station.setMeasurements(30.0f, 65f, 1008f);
    }
}
