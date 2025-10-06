package com.frustberg.ai.controller;
import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/ai") public class AiController { @GetMapping("/recommendations/{username}") public List<String> rec(@PathVariable String username){ return List.of("Prioritize urgent tasks","Batch similar tasks","Set 30-min focus windows"); } }
