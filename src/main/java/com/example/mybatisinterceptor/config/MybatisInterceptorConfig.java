package com.example.mybatisinterceptor.config;

import com.example.mybatisinterceptor.interceptor.MybatisSQLInterceptor;
import org.mybatis.spring.boot.autoconfigure.ConfigurationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MybatisInterceptorConfig {
    @Bean
    public MybatisSQLInterceptor mybatisSQLInterceptor() {
        return new MybatisSQLInterceptor();
    }

    @Bean
    public ConfigurationCustomizer configurationCustomizer(MybatisSQLInterceptor interceptor) {
        return new ConfigurationCustomizer() {
            @Override
            public void customize(org.apache.ibatis.session.Configuration configuration) {
                configuration.addInterceptor(interceptor);
            }
        };
    }
}
