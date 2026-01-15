package Prerequisites.API;

import org.testng.annotations.Test;

import java.util.Random;

import static io.restassured.RestAssured.given;

public class CreateUserAPI {

    public String idCreated = "TESTREST" + generateNumber();
    public String emailCreated = generateEmail();
    public void createUser(){
        //BDT - Behavioural Driven Testing
        //given -> reprezinta un set de conditii
        //when -> face o actiune
        //then -> verifica ca ceva se intampla
        given() // setul de conditii
                .baseUri("http://104.199.88.84/api/v1/users/signup")
                .contentType("application/json")
                .body("{\n" +
                        "    \"username\": \" " + idCreated + "\",\n" +
                        "    \"name\": \" " + idCreated + "\",\n" +
                        "    \"email\": \" " + emailCreated + "\",\n" +
                        "    \"password\": \"test1244\",\n" +
                        "    \"password_confirmation\": \"test1244\"\n" +
                        "}")
                .post()
                .getBody().prettyPrint();





    }
    public String generateEmail(){
        return "TESTRest" + idCreated + "@yopmail.com";
    }
    public static int generateNumber(){
        return new Random().nextInt(9999);
    }
}
