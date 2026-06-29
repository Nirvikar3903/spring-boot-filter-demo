package first.first.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import first.first.service.CounterService;

@RestController
public class CounterClient2Controller {

    @Autowired
    private CounterService counterService;

    @GetMapping("/client2")
    public String client2() {

        counterService.increment();

        return "Client 2 Counter = " + counterService.getCounter();
    }
}