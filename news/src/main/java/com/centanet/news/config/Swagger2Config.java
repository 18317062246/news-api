package com.centanet.news.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;
/**
 * @Author: wbdengtt
 * @Date: 2020/7/6 9:53
 */
@Configuration
@EnableSwagger2
public class Swagger2Config {
    public static final String SWAGGER2_SCAN_BASE_PACKAGE = "com.centanet.news.controller";
    public static final String VERSION = "1.0.0";

    @Bean
    public Docket createResetApi(){

        return new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(webApiInfo())
                .select()
                .apis(RequestHandlerSelectors.basePackage(SWAGGER2_SCAN_BASE_PACKAGE))
                .paths(PathSelectors.any())
                .build();
    }


    private ApiInfo webApiInfo(){
        // 设置标题，文档描述,版本
        return new ApiInfoBuilder()
                .title("中原资讯系统")
                .description("中原咨询系统接口")
                .version(VERSION)
                .contact(new Contact("邓天天","www.news.centanet.com","wbdengtt@centaline.com.cn"))
                .build();
    }
}
