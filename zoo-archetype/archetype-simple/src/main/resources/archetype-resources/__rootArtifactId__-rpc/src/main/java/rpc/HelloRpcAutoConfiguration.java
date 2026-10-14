/*
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0.txt
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and limitations under the License.
 */
#set( $symbol_pound = '#' )
#set( $symbol_dollar = '$' )
#set( $symbol_escape = '\' )
package ${package}.rpc;

import com.cowave.zoo.http.client.register.HttpClientFactoryBean;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;

/**
 * 问候客户端配置
 *
 * @author ${author}
 */
@AutoConfiguration
@ConditionalOnProperty(name = "hub.${rootArtifactId}.url")
public class HelloRpcAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean(HelloClient.class)
    public HttpClientFactoryBean<HelloClient> helloClient() {
        HttpClientFactoryBean<HelloClient> factory = new HttpClientFactoryBean<>();
        factory.setTargetClass(HelloClient.class);
        return factory;
    }
}
