package com.centanet.news.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/6 9:52
 */
@Configuration
@EnableTransactionManagement
@MapperScan("com.centanet.news.mapper")
public class MybatisPlusConfig {
}
