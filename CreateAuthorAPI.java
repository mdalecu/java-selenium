package Prerequisites.API;

import Prerequisites.Selenium.SeleniumHelper;

import java.util.Random;

import static io.restassured.RestAssured.given;

public class CreateAuthorAPI extends SeleniumHelper {
    String firstName = generateFirstName();
    String secondName = generateSecondName();
    int generateNumber = generateRandomNumber();

    public void createAuthor() {
        given()
                .baseUri("http://104.199.88.84/api/v1/authors/" + "TESTRest" + idCreated)
                .auth().basic(emailCreated, "Test1234")
                .contentType("application/json")
                .body("{\n" +
                        "  \"firstName\": \"" + firstName + "\",\n" +
                        "  \"lastName\": \"" + secondName + "\",\n" +
                        "  \"id\": " + generateNumber + "\n" +
                        "}")
                .post()
                .getBody().prettyPrint();
    }

    public String generateFirstName() {
        String[] myString = {"Ionescu", "Popescu", "Becali"};
        Random random = new Random();
        int index = random.nextInt(myString.length);
        System.out.println(myString[index]);
        return myString[index];
    }

    public String generateSecondName() {
        String[] myString = {"Gigi", "Ion", "Vasile"};
        Random random = new Random();
        int index = random.nextInt(myString.length);
        System.out.println(myString[index]);
        return myString[index];
    }

    public int generateRandomNumber() {
        return new Random().nextInt(99999);
    }
}