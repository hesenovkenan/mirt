package task4;

public class Weather {
    public double temperature;

    @Override
    public String toString() {
        return "Weather{" +
                "temperature=" + temperature +
                '}';

    }

    public Weather(double temperature){
        this.temperature=temperature;

    }
    public boolean isHot() {
       return temperature >30;
    }
}
