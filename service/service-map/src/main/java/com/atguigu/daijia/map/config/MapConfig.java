package com.atguigu.daijia.map.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;


/**
 *
 *  @author wdc。
 *  @date 2026/11/23 14:09。
 *
 **/
@Configuration
public class MapConfig {


    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
