package org.example.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class WeatherService {
    @Tool(description = "根据城市名称获取天气信息")
    public String getWeather(String city) {
        Map<String, String> map = Map.of("北京", "1111下雨频繁", "上海", "2222多云", "广州", "3333晴");
        return map.getOrDefault(city, "没有该城市的天气信息");
    }
}
