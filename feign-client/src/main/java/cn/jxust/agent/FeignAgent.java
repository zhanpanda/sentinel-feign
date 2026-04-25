package cn.jxust.agent;

import cn.jxust.service.FallbackService;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(value="feign-provider", fallback= FallbackService.class)
public interface FeignAgent {
    @GetMapping("/api/feign-provider/test/test")
    String test();
}
