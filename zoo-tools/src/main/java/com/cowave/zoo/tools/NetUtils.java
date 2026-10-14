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
package com.cowave.zoo.tools;

import lombok.Getter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.net.*;
import java.util.*;

/**
 * @author shanhuiming
 */
public class NetUtils {

    /**
     * ip转int
     */
    public static int ipv4ToInt(String ip) {
        if (ip == null) {
            throw new IllegalArgumentException("IP must not be null");
        }

        String[] parts = ip.trim().split("\\.", -1);
        if (parts.length != 4) {
            throw new IllegalArgumentException("Invalid ip format: " + ip);
        }
        int result = 0;
        for (String part : parts) {
            if (!part.matches("[0-9]{1,3}")) {
                throw new IllegalArgumentException("Invalid ip format: " + ip);
            }

            int octet = Integer.parseInt(part);
            if (octet > 255) {
                throw new IllegalArgumentException("Invalid ip format: " + ip);
            }
            result = (result << 8) | octet;
        }
        return result;
    }

    /**
     * int转ip
     */
    public static String intToIpv4(int ipInt) {
        return String.format("%d.%d.%d.%d",
                (ipInt >>> 24) & 0xFF,
                (ipInt >>> 16) & 0xFF,
                (ipInt >>> 8) & 0xFF,
                ipInt & 0xFF);
    }

    /**
     * 本地ip列表
     */
    public static List<String> getLocalIps() throws SocketException {
        List<String> list = new ArrayList<>();
        Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
        while (interfaces.hasMoreElements()) {
            NetworkInterface networkInterface = interfaces.nextElement();
            Enumeration<InetAddress> addresses = networkInterface.getInetAddresses();
            while (addresses.hasMoreElements()) {
                InetAddress address = addresses.nextElement();
                if (!address.isLoopbackAddress() && address.getHostAddress().indexOf(':') == -1) {
                    list.add(address.getHostAddress());
                }
            }
        }
        return list;
    }

    /**
     * 检测socket连接
     */
    public static boolean validSocket(String ip, Integer port) {
        return validSocket(ip, port, 3 * 1000);
    }

    /**
     * 检测socket连接
     */
    public static boolean validSocket(String ip, Integer port, int timeout) {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(ip, port), timeout);
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    @Getter
    public static class IpMask {
        private final int network;
        private final int mask;

        public IpMask(String ipMask) {
            if (ipMask == null) {
                throw new IllegalArgumentException("IP mask must not be null");
            }

            String[] parts = ipMask.trim().split("/", -1);
            if (parts.length > 2 || (parts.length == 2 && !parts[1].matches("[0-9]{1,2}"))) {
                throw new IllegalArgumentException("Invalid ip mask: " + ipMask);
            }

            String ip = parts[0];
            int prefix = parts.length > 1 ? Integer.parseInt(parts[1]) : 32;
            if (prefix > 32) {
                throw new IllegalArgumentException("Invalid ip mask: " + ipMask);
            }

            this.mask = prefix == 0 ? 0 : -(1 << (32 - prefix));
            this.network = ipv4ToInt(ip) & mask;
        }

        @JsonCreator
        private IpMask(@JsonProperty("network") int network, @JsonProperty("mask") int mask) {
            this.network = network;
            this.mask = mask;
        }

        public boolean contains(String ip){
            return contains(ipv4ToInt(ip));
        }

        public boolean contains(int ipInt) {
            return (ipInt & mask) == network;
        }
    }

    /**
     * hostIp
     */
    public static String hostIp(){
        InetAddress inetAddress = findFirstNonLoopbackAddress();
        if (inetAddress == null) {
            return "";
        }
        return inetAddress.getHostAddress();
    }

    /**
     * hostName
     */
    public static String hostName(){
        InetAddress inetAddress = findFirstNonLoopbackAddress();
        if (inetAddress == null) {
            return "";
        }
        return inetAddress.getHostName();
    }

    private static InetAddress findFirstNonLoopbackAddress() {
        InetAddress result = null;

        try {
            int lowest = Integer.MAX_VALUE;
            for (Enumeration<NetworkInterface> nics = NetworkInterface.getNetworkInterfaces(); nics.hasMoreElements();) {
                NetworkInterface ifc = nics.nextElement();
                if (ifc.isUp()) {
                    if (ifc.getIndex() < lowest || result == null) {
                        lowest = ifc.getIndex();
                    } else {
                        continue;
                    }

                    for (Enumeration<InetAddress> addrs = ifc.getInetAddresses(); addrs.hasMoreElements(); ) {
                        InetAddress address = addrs.nextElement();
                        boolean isLegalIpVersion = Boolean.parseBoolean(System.getProperty("java.net.preferIPv6Addresses"))
                                ? address instanceof Inet6Address : address instanceof Inet4Address;
                        if (isLegalIpVersion && !address.isLoopbackAddress()) {
                            result = address;
                        }
                    }

                }
            }
        } catch (Exception ignore) {}
        if (result != null) {
            return result;
        }
        try {
            return InetAddress.getLocalHost();
        } catch (UnknownHostException ignore) {
        }
        return null;
    }
}
