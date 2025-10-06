package com.frustberg.analytics.controller;
import com.frustberg.analytics.client.OrderClient; import org.springframework.web.bind.annotation.*; import java.util.List; import java.util.Map;
@RestController @RequestMapping("/api/analytics") public class AnalyticsController { private final OrderClient client; public AnalyticsController(OrderClient c){this.client=c;} @GetMapping("/user/{username}") public Object user(@PathVariable String username){ List<Map<String,Object>> orders = client.getByUser(username); long total = orders.size(); return Map.of("username",username,"totalOrders",total); } }
