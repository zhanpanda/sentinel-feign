package cn.jxust.controller;

import cn.jxust.agent.FeignAgent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/feign-client/client")
public class ClientController {
    @Autowired
    private FeignAgent feignAgent;

    @GetMapping("/test")
    public String test() {
        return feignAgent.test();
    }
}
