package cn.jxust.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/feign-provider/test")
public class TestController {

    @GetMapping("/test")
    public String test() {
        return "feign-provider-test";
    }
}
