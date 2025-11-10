package com.example.creemdemo;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.SerializationFeature;

public class JsonUtil {

    public static final ObjectMapper PRETTY_PRINT_MAPPER = createPrettyPrintMapper();

    private static ObjectMapper createPrettyPrintMapper() {
        ObjectMapper mapper = new ObjectMapper();
        // 自动注册 JavaTimeModule 等模块
        mapper.findAndRegisterModules();
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        // 1. Pretty print
        mapper.enable(SerializationFeature.INDENT_OUTPUT);

        // 2. 序列化 null 值
        mapper.setSerializationInclusion(JsonInclude.Include.ALWAYS);

        // 3. 使用 snake_case 命名策略
        mapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);

        return mapper;
    }

    public static String toJson(Object obj) {
        try {
            return PRETTY_PRINT_MAPPER.writeValueAsString(obj);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
