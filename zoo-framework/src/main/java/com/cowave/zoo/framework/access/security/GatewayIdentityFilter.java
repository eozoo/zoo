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

import com.cowave.zoo.framework.access.Access;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Map;
import java.util.Set;

import static com.cowave.zoo.http.client.constants.HttpCode.UNAUTHORIZED;

/**
 * @author shanhuiming
 */
class GatewayIdentityFilter extends OncePerRequestFilter {

    private final RequestMatcher anonymousMatcher;

    private final ObjectMapper objectMapper;

    private final BearerTokenDelegate tokenDelegate;

    GatewayIdentityFilter(String[] ignoreUrls, Map<String, Set<String>> anonymousUrls,
                          ObjectMapper objectMapper, BearerTokenDelegate tokenDelegate) {
        this.objectMapper = objectMapper;
        this.tokenDelegate = tokenDelegate;
        this.anonymousMatcher = AccessUtils.createRequestMatcher(ignoreUrls, anonymousUrls);
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain chain) throws ServletException, IOException {
        if (anonymousMatcher.matches(request)) {
            chain.doFilter(request, response);
            return;
        }

        AccessUserDetails user = Access.userDetails();
        if (user == null) {
            AccessUtils.writeResponse(response, UNAUTHORIZED,
                    "frame.auth.access.empty", objectMapper, tokenDelegate.alwaysReturnHttp200());
            return;
        }

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
        authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        chain.doFilter(request, response);
    }
}
