package com.cowave.zoo.framework.support.mybatis;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.cowave.zoo.framework.support.mybatis.handler.AccessMetaObjectHandler;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author shanhuiming
 */
@Configuration(proxyBeanMethods = false)
@ConditionalOnClass(MetaObjectHandler.class)
public class AccessFillConfiguration {

    @Bean
    @ConditionalOnMissingBean(MetaObjectHandler.class)
    public MetaObjectHandler auditMetaObjectHandler() {
        return new AccessMetaObjectHandler();
    }
}
