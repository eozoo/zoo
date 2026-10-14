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

/**
 * 待加载的 OAuth 授权令牌。
 *
 * @param ownerIndex 在线设备展示行的索引，用于挂载账号的授权记录
 * @param userAccount 授权令牌所属账号
 * @param tokenKey 授权令牌的存储键
 * @author shanhuiming
 */
public record OnlineRecord(int ownerIndex, String userAccount, String tokenKey) {

}
