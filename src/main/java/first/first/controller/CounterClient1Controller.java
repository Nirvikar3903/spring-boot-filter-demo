package first.first.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import first.first.service.CounterService;

@RestController
public class CounterClient1Controller {

    @Autowired
    private CounterService counterService;

    @GetMapping("/client1")
    public String client1() {

        counterService.increment();

        return "Client 1 Counter = " + counterService.getCounter();
    }
}