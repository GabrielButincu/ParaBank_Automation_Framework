package api;

import io.restassured.RestAssured;
import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.*;

import java.util.function.Supplier;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PetStoreApiTests {

    private static final String petName = "AutoTestPet";
    private static final String petStatus = "available";
    private static final String updatedStatus = "sold";
    private static long petId;

    private static final int MAX_RETRIES = 5;
    private static final int RETRY_DELAY_MS = 2000;

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "https://petstore.swagger.io/v2";
        petId = generateUniquePetId();
    }

    @Test
    @Order(1)
    public void testCleanUpPetIfExists() {
        System.out.println("=== TEST 1: CLEANUP PET IF EXISTS ===");

        int statusCode = doWithRetryResult(() ->
                given()
                        .pathParam("petId", petId)
                        .when()
                        .get("/pet/{petId}")
                        .then()
                        .extract().statusCode()
        );

        waitForPersistence();

        if (statusCode == 200) {
            System.out.println("Pet with ID " + petId + " already exists. Deleting...");
            doWithRetry(() ->
                    given()
                            .pathParam("petId", petId)
                            .when()
                            .delete("/pet/{petId}")
                            .then()
                            .statusCode(200)
            );
            waitForPersistence();

            doWithRetry(() ->
                    given()
                            .pathParam("petId", petId)
                            .when()
                            .get("/pet/{petId}")
                            .then()
                            .statusCode(404)
            );
            System.out.println("Pet deleted successfully.");
        } else {
            System.out.println("No existing pet found for ID " + petId + ". Ready to proceed.");
        }
    }

    @Test
    @Order(2)
    public void testAddNewPet() {
        String petJson = createPetJson(petId, petName, petStatus, "TestCategory");

        System.out.println("=== TEST 2: ADD PET ===");
        System.out.println("Adding pet with ID: " + petId);

        doWithRetry(() ->
                given()
                        .contentType("application/json")
                        .body(petJson)
                        .when()
                        .post("/pet")
                        .then()
                        .statusCode(200)
                        .body("id", equalTo((int) petId))
                        .body("name", equalTo(petName))
                        .body("status", equalTo(petStatus))
        );
        waitForPersistence();
    }

    @Test
    @Order(3)
    public void testRetrievePetByIdAndVerifyDetails() {
        waitForPersistence();
        System.out.println("=== TEST 3: RETRIEVE PET AND VERIFY DETAILS ===");

        doWithRetry(() ->
                given()
                        .pathParam("petId", petId)
                        .when()
                        .get("/pet/{petId}")
                        .then()
                        .statusCode(200)
                        .body("id", equalTo((int) petId))
                        .body("name", equalTo(petName))
                        .body("status", equalTo(petStatus))
        );
    }

    @Test
    @Order(4)
    public void testUpdatePetStatus() {
        System.out.println("=== TEST 4: UPDATE PET STATUS ===");
        String updatedPetJson = createPetJson(petId, petName, updatedStatus, "TestCategory");

        doWithRetry(() ->
                given()
                        .contentType("application/json")
                        .body(updatedPetJson)
                        .when()
                        .put("/pet")
                        .then()
                        .statusCode(200)
                        .body("id", equalTo((int) petId))
                        .body("name", equalTo(petName))
                        .body("status", equalTo(updatedStatus))
        );
        waitForPersistence();
    }

    @Test
    @Order(5)
    public void testVerifyStatusChangePersists() {
        waitForPersistence();
        System.out.println("=== TEST 5: VERIFY STATUS CHANGE PERSISTS ===");

        doWithRetry(() ->
                given()
                        .pathParam("petId", petId)
                        .when()
                        .get("/pet/{petId}")
                        .then()
                        .statusCode(200)
                        .body("id", equalTo((int) petId))
                        .body("name", equalTo(petName))
                        .body("status", equalTo(updatedStatus))
        );
    }

    @Test
    @Order(6)
    public void testDeletePetAndConfirmNonExistence() {
        waitForPersistence();
        System.out.println("=== TEST 6: DELETE PET AND CONFIRM NON-EXISTENCE ===");

        doWithRetry(() ->
                given()
                        .pathParam("petId", petId)
                        .when()
                        .delete("/pet/{petId}")
                        .then()
                        .statusCode(200)
        );
        waitForPersistence();

        doWithRetry(() ->
                given()
                        .pathParam("petId", petId)
                        .when()
                        .get("/pet/{petId}")
                        .then()
                        .statusCode(404)
        );

        System.out.println("Confirmed pet no longer exists.");
    }


    private static long generateUniquePetId() {
        return System.currentTimeMillis() % 900000 + 100000;
    }

    private static void waitForPersistence() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private String createPetJson(long id, String name, String status, String categoryName) {
        return "{\n" +
                "  \"id\": " + id + ",\n" +
                "  \"category\": {\n" +
                "    \"id\": 1,\n" +
                "    \"name\": \"" + categoryName + "\"\n" +
                "  },\n" +
                "  \"name\": \"" + name + "\",\n" +
                "  \"photoUrls\": [\n" +
                "    \"string\"\n" +
                "  ],\n" +
                "  \"tags\": [\n" +
                "    {\n" +
                "      \"id\": 1,\n" +
                "      \"name\": \"tag1\"\n" +
                "    }\n" +
                "  ],\n" +
                "  \"status\": \"" + status + "\"\n" +
                "}";
    }

    /**
     * Retry wrapper for Rest-Assured calls (void)
     */
    private static void doWithRetry(RunnableRequest action) {
        int attempt = 0;
        while (attempt < MAX_RETRIES) {
            try {
                action.run();
                return; // success
            } catch (AssertionError | Exception e) {
                attempt++;
                if (attempt < MAX_RETRIES) {
                    System.out.println("Attempt " + attempt + " failed. Retrying in " + RETRY_DELAY_MS + " ms...");
                    try {
                        Thread.sleep(RETRY_DELAY_MS);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                } else {
                    throw e;
                }
            }
        }
    }

    /**
     * Retry wrapper for Rest-Assured calls that return a value (e.g. statusCode)
     */
    private static <T> T doWithRetryResult(Supplier<T> supplier) {
        int attempt = 0;
        while (attempt < MAX_RETRIES) {
            try {
                return supplier.get();
            } catch (AssertionError | Exception e) {
                attempt++;
                if (attempt < MAX_RETRIES) {
                    System.out.println("Attempt " + attempt + " failed. Retrying in " + RETRY_DELAY_MS + " ms...");
                    try {
                        Thread.sleep(RETRY_DELAY_MS);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                } else {
                    throw e;
                }
            }
        }
        throw new RuntimeException("Retries exceeded without success");
    }

    @FunctionalInterface
    interface RunnableRequest {
        ValidatableResponse run();
    }
}
