package org.jboss.pnc.bifrost.endpoint;

import static io.restassured.RestAssured.given;

import jakarta.inject.Inject;

import org.jboss.pnc.bifrost.endpoint.provider.DataProviderMock;
import org.jboss.pnc.bifrost.mock.LineProducer;
import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;

/**
 * A read-only service account with only pnc-app-bifrost-final-logs-read reads logs, but can't change them.
 */
@QuarkusTest
@TestSecurity(user = "serviceAccount", roles = "pnc-app-bifrost-final-logs-read")
public class FinalLogReadRoleTest {

    @Inject
    DataProviderMock dataProvider;

    @Test
    public void finalLogReadRoleShouldReadLogs() {
        dataProvider.clear();
        dataProvider.addAllLines(LineProducer.getLines(3, "abc123"));
        try {
            given().when().get("/text").then().statusCode(200);
        } finally {
            dataProvider.clear(); // the mock is shared with the other tests
        }
        // 404: authorized, there is just no final log for that build
        given().when().get("/final-log/1234/build-log").then().statusCode(404);
        given().when().get("/final-log/1234/build-log/size").then().statusCode(404);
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
