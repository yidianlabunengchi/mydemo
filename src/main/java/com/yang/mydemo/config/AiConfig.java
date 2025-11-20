package com.yang.mydemo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Value("${spring.dashscope.api-key}")
    private String api_key;

    @Value("${spring.dashscope.base-url}")
    private String base_url;

//    @Bean
//    public DashScopeApi dashScopeApi() {
//        return DashScopeApi.builder()
//                .apiKey(api_key)
//                .build();
//    }
}
