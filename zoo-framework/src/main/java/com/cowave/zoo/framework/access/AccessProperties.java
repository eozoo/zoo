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
package com.cowave.zoo.framework.access;

import com.cowave.zoo.framework.access.security.AccessUser;
import com.cowave.zoo.framework.access.security.AuthMode;
import com.cowave.zoo.framework.access.security.VerifyMode;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

import static com.cowave.zoo.framework.access.security.AuthMode.BASIC;

/**
 * @author shanhuiming
 */
@Data
@RefreshScope
@Component
@ConfigurationProperties("spring.access")
public class AccessProperties {

    /**
     * AccessResponse是否永远200
     */
    private boolean alwaysSuccess;

    /**
     * AccessFilter拦截的url
     */
    private String[] filter = {"/*"};

    /**
     * CSP白名单
     * <p/> script-src 'self'
     * <p/> default-src * data: blob: 'unsafe-inline' 'unsafe-eval'
     */
    private String contentSecurityPolicy;

    /**
     * 跨域设置
     */
    private CrossControl cross = new CrossControl();

    /**
     * Access鉴权配置
     */
    private AuthConfig auth;

    /**
     * OAuth授权配置
     */
    private OauthConfig oauth;

    public boolean authEnable() {
        return authVerifyMode() == VerifyMode.LOCAL;
    }

    public VerifyMode authVerifyMode() {
        return Optional.ofNullable(auth).map(AuthConfig::getVerifyMode).orElse(VerifyMode.DISABLED);
    }

    public AuthMode authMode() {
        return Optional.ofNullable(auth).map(auth -> auth.mode).orElse(BASIC);
    }

    public String[] authUrls() {
        return Optional.ofNullable(auth).map(auth -> auth.authUrls).orElse(null);
    }

    public String[] ignoreUrls() {
        return Optional.ofNullable(auth).map(auth -> auth.ignoreUrls).orElse(null);
    }

    public String[] basicUrls() {
        return Optional.ofNullable(auth).map(auth -> auth.basicUrls).orElse(null);
    }

    public boolean basicWithConfigUser() {
        return Optional.ofNullable(auth).map(auth -> auth.basicWithConfigUser).orElse(false);
    }

    public List<AccessUser> accessUsers() {
        return Optional.ofNullable(auth).map(auth -> auth.users).orElse(List.of(AccessUser.defaultUser()));
    }

    public String tokenStore() {
        return Optional.ofNullable(auth).map(auth -> auth.tokenStore).orElse("header");
    }

    public String tokenKey() {
        return Optional.ofNullable(auth).map(auth -> auth.tokenKey).orElse("Authorization");
    }

    public int accessExpire() {
        return Optional.ofNullable(auth).map(auth -> auth.accessExpire).orElse(86400);
    }

    public String algorithm() {
        return Optional.ofNullable(auth).map(auth -> auth.algorithm).orElse("HS512");
    }

    public String accessSecret() {
        return Optional.ofNullable(auth).map(auth -> auth.accessSecret)
                .orElse("access-secret-change-this-value-0123456789-abcdefghijklmnopqrstuvwxyz");
    }

    public String accessPublicKey() {
        return Optional.ofNullable(auth).map(auth -> auth.accessPublicKey).orElse(null);
    }

    public String accessPrivateKey() {
        return Optional.ofNullable(auth).map(auth -> auth.accessPrivateKey).orElse(null);
    }

    public int refreshExpire() {
        return Optional.ofNullable(auth).map(auth -> auth.refreshExpire).orElse(86400 * 7);
    }

    public String refreshSecret() {
        return Optional.ofNullable(auth).map(auth -> auth.refreshSecret)
                .orElse("refresh-secret-change-this-value-0123456789-abcdefghijklmnopqrstuvwxyz");
    }

    public String refreshPublicKey() {
        return Optional.ofNullable(auth).map(auth -> auth.refreshPublicKey).orElse(null);
    }

    public String refreshPrivateKey() {
        return Optional.ofNullable(auth).map(auth -> auth.refreshPrivateKey).orElse(null);
    }

    public String oauthAppId() {
        return Optional.ofNullable(oauth).map(oauth -> oauth.appId).orElse(null);
    }

    public String oauthAppSecret() {
        return Optional.ofNullable(oauth).map(oauth -> oauth.appSecret).orElse(null);
    }

    public String oauthAppRedirectUri() {
        return Optional.ofNullable(oauth).map(oauth -> oauth.appRedirectUri).orElse(null);
    }

    public String oauthCodeUri() {
        return Optional.ofNullable(oauth).map(oauth -> oauth.oauthCodeUri).orElse(null);
    }

    public String oauthTokenUri() {
        return Optional.ofNullable(oauth).map(oauth -> oauth.oauthTokenUri).orElse(null);
    }

    @Data
    public static class CrossControl {

        /**
         * 跨域调用允许的域名
         */
        private String allowOrigin = "*";

        /**
         * 跨域调用允许的方法
         */
        private String allowMethods = "*";

        /**
         * 跨域调用允许的Header
         */
        private String allowHeaders = "*";

        /**
         * 跨域调用允许包含用户凭据
         */
        private boolean allowCredentials = true;
    }

    @Data
    public static class AuthConfig {

        /**
         * 访问认证模式
         */
        private VerifyMode verifyMode = VerifyMode.DISABLED;

        /**
         * 默认用户
         */
        private List<AccessUser> users = List.of(AccessUser.defaultUser());

        /**
         * 认证方式：（basic、access、access-refresh）
         */
        private AuthMode mode = BASIC;

        /**
         * 认证的url
         */
        private String[] authUrls;

        /**
         * 忽略的url
         */
        private String[] ignoreUrls;

        /**
         * Token模式中使用basic认证的url
         */
        private String[] basicUrls;

        /**
         * basic认证使用配置用户
         */
        private boolean basicWithConfigUser = false;

        /**
         * Token保存方式（header、cookie）
         */
        private String tokenStore = "header";

        /**
         * Token保存的key
         */
        private String tokenKey = "Authorization";

        /**
         * JWT签名算法，默认HS512。可选: HS256、HS384、HS512、RS256、RS384、RS512、ES256、ES384、ES512
         */
        private String algorithm = "HS512";

        /**
         * accessToken超时
         */
        private int accessExpire = 86400;

        /**
         * accessToken密钥
         */
        private String accessSecret = "access-secret-change-this-value-0123456789-abcdefghijklmnopqrstuvwxyz";

        /**
         * accessToken验签公钥（RSA/EC时使用，支持PEM字符串 或 file:/path/to/key.pem）
         */
        private String accessPublicKey;

        /**
         * accessToken签名私钥（RSA/EC时使用，支持PEM字符串 或 file:/path/to/key.pem）
         */
        private String accessPrivateKey;

        /**
         * refreshToken超时
         */
        private int refreshExpire = 3600 * 24 * 7;

        /**
         * refreshToken密钥
         */
        private String refreshSecret = "refresh-secret-change-this-value-0123456789-abcdefghijklmnopqrstuvwxyz";

        /**
         * refreshToken验签公钥（RSA/EC时使用，支持PEM字符串 或 file:/path/to/key.pem）
         */
        private String refreshPublicKey;

        /**
         * refreshToken签名私钥（RSA/EC时使用，支持PEM字符串 或 file:/path/to/key.pem）
         */
        private String refreshPrivateKey;
    }

    @Data
    public static class OauthConfig {

        /**
         * 应用id
         */
        private String appId;

        /**
         * 应用密钥
         */
        private String appSecret;

        /**
         * 重定向地址
         */
        private String appRedirectUri;

        /**
         * 授权码地址
         */
        private String oauthCodeUri;

        /**
         * 令牌地址
         */
        private String oauthTokenUri;
    }
}
