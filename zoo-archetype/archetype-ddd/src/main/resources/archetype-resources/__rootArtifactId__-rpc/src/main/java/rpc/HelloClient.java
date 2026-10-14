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

import ${package}.rpc.proto.entity.HelloResponse;
import com.cowave.zoo.http.client.annotation.HttpClient;
import com.cowave.zoo.http.client.annotation.HttpLine;
import com.cowave.zoo.http.client.invoke.codec.decoder.ResponseDecoder;

/**
 * 问候接口客户端
 *
 * @author ${author}
 */
@HttpClient(url = "$symbol_dollar{hub.${rootArtifactId}.url}", decoder = ResponseDecoder.class)
public interface HelloClient {

    /**
     * 查询问候语
     */
    @HttpLine("GET #if(${serverPath} == '/')/api/rpc/hello#else${serverPath}/api/rpc/hello#end")
    HelloResponse greeting();
}
