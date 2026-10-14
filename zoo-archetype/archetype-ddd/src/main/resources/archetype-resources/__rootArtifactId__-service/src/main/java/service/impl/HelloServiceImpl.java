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
package ${package}.service.impl;

import ${package}.domain.repository.facade.HelloRepositoryFacade;
import ${package}.service.HelloService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 问候查询服务实现
 *
 * @author ${author}
 */
@RequiredArgsConstructor
@Service
public class HelloServiceImpl implements HelloService {
    private final HelloRepositoryFacade helloRepositoryFacade;

    @Override
    public String greeting() {
        return helloRepositoryFacade.queryGreeting();
    }
}
