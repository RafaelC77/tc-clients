package tech.challenge.controller;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import tech.challenge.entities.ClientEntity;
import tech.challenge.services.ClientService;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

@QuarkusTest
public class ClientControllerTest {

    @Inject
    ClientService clientService;

    @Test
    @Transactional
    public void testSaveClient() {
        var clientId = "550e8400-e29b-41d4-a716-446655440000";

        ClientEntity newClient = new ClientEntity();

        newClient.setName("Name");
        newClient.setCpf("99999999999");
        newClient.setAge(20);
        newClient.setEmail("test@mail.com");

        given()
                .contentType("application/json")
                .body(newClient)
                .when().post("/clients")
                .then()
                .statusCode(201);

    }

    @Test
    public void testGetAllClients() {
        given()
                .when().get("/clients")
                .then()
                .statusCode(200);
    }
}
