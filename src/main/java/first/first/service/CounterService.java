package first.first.service;

import org.springframework.stereotype.Service;

@Service
public class CounterService {

    private int counter = 0;

    public void setCounter(int counter) {
        this.counter = counter;
    }

    public int getCounter() {
        return counter;
    }

    public void increment() {
        counter++;
    }
}