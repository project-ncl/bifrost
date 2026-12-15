package org.jboss.pnc.bifrost.endpoint;

import static io.restassured.RestAssured.given;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;

/**
 * A read-only service account with only pnc-app-bifrost-final-logs-read reads final logs, but can't read live logs or
 * change final logs.
 */
@QuarkusTest
@TestSecurity(user = "serviceAccount", roles = "pnc-app-bifrost-final-logs-read")
public class FinalLogReadRoleTest {

    @Test
    public void finalLogReadRoleShouldReadFinalLogs() {
        // 404: authorized, there is just no final log for that build
        given().when().get("/final-log/1234/build-log").then().statusCode(404);
        given().when().get("/final-log/1234/build-log/size").then().statusCode(404);
    }

    @Test
    public void finalLogReadRoleShouldNotReadLiveLogs() {
        given().when().get("/text").then().statusCode(403);
        given().when().get("/").then().statusCode(403);
        given().when().get("/metadata").then().statusCode(403);
    }

    @Test
    public void finalLogReadRoleShouldNotDeleteFinalLogs() {
        given().when().delete("/final-log/1234/delete").then().statusCode(403);
    }

    @Test
    @TestSecurity(user = "otherAccount", roles = "some-other-role")
    public void otherRoleShouldNotReadLogs() {
        given().when().get("/text").then().statusCode(403);
        given().when().get("/final-log/1234/build-log").then().statusCode(403);
    }
}
