package normal;

import java.util.ArrayList;
import java.util.List;

public class ObserverDesignPattern {

    public static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();

        Observer tvObserver = new TVObserver();
        Observer mobileObserver = new MobileObserver();

        weatherStation.addObserver(tvObserver);
        weatherStation.addObserver(mobileObserver);

        weatherStation.setWeather("Sunny");
        weatherStation.setWeather("Rainy");
        weatherStation.setWeather("Cloudy");

    }

}

interface Observer {
    void update(String weather);
}

interface Subject {
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyUsers();
}

class WeatherStation implements Subject {

    List<Observer> observerList = new ArrayList<>();
    String weather;

    @Override
    public void addObserver(Observer observer) {
        observerList.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observerList.remove(observer);
    }

    @Override
    public void notifyUsers() {
        for (Observer observer : observerList) {
            observer.update(weather);
        }
    }

    public void setWeather(String weather) {
        this.weather = weather;
        notifyUsers();
    }

}

class TVObserver implements  Observer {

    String weather;

    @Override
    public void update(String weather) {
        this.weather = weather;
        display();
    }

    private void display() {
        System.out.println("TV Displaying weather " + this.weather);
    }
}

class MobileObserver implements Observer {
    String weather;

    @Override
    public void update(String weather) {
        this.weather = weather;
        display();
    }

    private void display() {
        System.out.println("Mobile displaying weather " + this.weather);
    }
}
