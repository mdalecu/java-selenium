package Prerequisites.API;

import Prerequisites.Selenium.SeleniumHelper;
import org.testng.annotations.Test;

import java.util.Random;

import static io.restassured.RestAssured.given;

public class CreateBookAPI extends SeleniumHelper {
    String generatedBook = generateBook();
    String generatedAuthor = generateAuthor();
    public void createBook(){
        given() // setul de conditii
                .baseUri("http://104.199.88.84/api/v1/books/" + "TESTRest" + idCreated)
                .contentType("application/json")
                .auth().basic(emailCreated, "Test1234")
                .body("{\n" +
                        "  \"name\": \"" + generatedBook +"\",\n" +
                        "  \"total\": \"\""+ generateNumber() +"\"\",\n" +
                        "  \"available\": \""+ generateNumber() +"\",\n" +
                        "  \"authors\": \""+ generatedAuthor+ "\",\n" +
                        "  \"id\": 0,\n" +
                        "}")
                .post()
                .getBody().prettyPrint();
    }
    public String generateBook(){
        String[] myString = {"Cartea1", "Cartea2", "Cartea3"};
        Random random = new Random();
        int index = random.nextInt(myString.length);
        System.out.println(myString[index]);
        return myString[index];
    }
    /*public String generateAuthor(){
        return firstName + secondName;
    }*/
}

