/**
 * JBoss, Home of Professional Open Source.
 * Copyright 2021 Red Hat, Inc., and individual contributors
 * as indicated by the @author tags.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.jboss.pnc.bifrost.constants;

public class UserRoles {

    public static final String USERS = "pnc-users";
    public static final String USERS_ADMIN = "pnc-users-admin";
    public static final String BIFROST_FINAL_LOG_CREATE = "pnc-app-bifrost-final-log-create";
    public static final String BIFROST_FINAL_LOG_DELETE = "pnc-app-bifrost-final-log-delete";
    /** Role used by read-only service accounts to read logs: final logs and the /text, /lines and metadata endpoints */
    public static final String BIFROST_FINAL_LOG_READ = "pnc-app-bifrost-final-logs-read";
}
