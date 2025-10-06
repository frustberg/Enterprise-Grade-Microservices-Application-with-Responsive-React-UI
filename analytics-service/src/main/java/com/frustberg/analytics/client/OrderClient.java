package com.frustberg.analytics.client;
import org.springframework.cloud.openfeign.FeignClient; import org.springframework.web.bind.annotation.GetMapping; import org.springframework.web.bind.annotation.PathVariable; import java.util.List; import java.util.Map;
@FeignClient(name = "order-service", url = "${order-service.url}") public interface OrderClient { @GetMapping("/user/{username}") List<Map<String,Object>> getByUser(@PathVariable("username") String username); }
