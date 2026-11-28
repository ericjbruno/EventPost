/*
 * Copyright 2019-2026 Eric J. Bruno, Allure Technology, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package sselibrary;

/**
 * Finds the EventPost server's address, such as
 * {@code https://events.example.com:8443/eventpost}.
 *
 * The first of these that is set wins:
 * <ol>
 *   <li>the {@code eventpost.url} system property
 *       ({@code java -Deventpost.url=... -jar ...})</li>
 *   <li>the {@code EVENTPOST_URL} environment variable</li>
 *   <li>the default the caller passes in</li>
 * </ol>
 *
 * The address may end in {@code /api}, the form the sample apps use for
 * {@code EVENTPOST_URL}, so one value works for both.
 *
 * Use an {@code https://} address to connect over TLS.
 */
public final class ServerAddress {

    public static final String PROPERTY = "eventpost.url";
    public static final String ENV = "EVENTPOST_URL";

    private ServerAddress() {
    }

    public static String get(String defaultAddress) {
        String address = System.getProperty(PROPERTY);
        if (address == null || address.isBlank()) {
            address = System.getenv(ENV);
        }
        if (address == null || address.isBlank()) {
            address = defaultAddress;
        }
        address = address.trim();
        while (address.endsWith("/")) {
            address = address.substring(0, address.length() - 1);
        }
        // Accept the sample apps' form of the address, which ends in /api
        if (address.endsWith("/api")) {
            address = address.substring(0, address.length() - 4);
        }
        return address;
    }
}
