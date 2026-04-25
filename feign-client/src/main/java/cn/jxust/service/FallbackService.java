package cn.jxust.service;

import cn.jxust.agent.FeignAgent;
import org.springframework.stereotype.Component;

@Component
public class FallbackService implements FeignAgent {
    @Override
    public String test() {
        return "系统繁忙";
    }
}
