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
package com.cowave.zoo.framework.access.security;

import com.cowave.zoo.http.client.asserts.I18Messages;
import com.cowave.zoo.http.client.response.Response;
import com.cowave.zoo.http.client.response.ResponseCode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.MediaType;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import org.apache.commons.lang3.ArrayUtils;
import org.springframework.http.HttpMethod;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;

import java.util.*;

import static com.cowave.zoo.http.client.constants.HttpCode.SUCCESS;

/**
 * @author shanhuiming
 */
public final class AccessUtils {

    static RequestMatcher createRequestMatcher(String[] ignoreUrls, Map<String, Set<String>> anonymousUrls) {
        PathPatternRequestMatcher.Builder paths = PathPatternRequestMatcher.withDefaults();
        List<RequestMatcher> matchers = new ArrayList<>();
        if (ArrayUtils.isNotEmpty(ignoreUrls)) {
            Arrays.stream(ignoreUrls).map(paths::matcher).forEach(matchers::add);
        }

        if (anonymousUrls != null && !anonymousUrls.isEmpty()) {
            for (Map.Entry<String, Set<String>> entry : anonymousUrls.entrySet()) {
                String method = entry.getKey();
                Set<String> urls = entry.getValue();
                if ("ALL".equals(method)) {
                    urls.stream().map(paths::matcher).forEach(matchers::add);
                } else {
                    HttpMethod httpMethod = HttpMethod.valueOf(method);
                    urls.stream().map(url -> paths.matcher(httpMethod, url)).forEach(matchers::add);
                }
            }
        }
        return request -> matchers.stream().anyMatch(matcher -> matcher.matches(request));
    }

    public static void writeResponse(HttpServletResponse response, ResponseCode responseCode, String messageKey,
                                     ObjectMapper objectMapper, boolean alwaysReturnHttp200) throws IOException {
        int httpStatus = alwaysReturnHttp200 ? SUCCESS.getStatus() : responseCode.getStatus();
        response.setStatus(httpStatus);
        response.setCharacterEncoding("UTF-8");
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        try (PrintWriter writer = response.getWriter()) {
            writer.write(objectMapper.writeValueAsString(Response.msg(responseCode, I18Messages.msg(messageKey))));
        }
    }
}
