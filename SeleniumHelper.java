package Prerequisites.Selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Random;

import static io.restassured.RestAssured.given;

public class SeleniumHelper {
    public WebDriver driver;
    WebDriverWait wait;
    public String url = "http://lib.academiatestarii.ro/";

    @BeforeMethod
    public void openBrowser() {
        System.setProperty("webdriver.chrome.driver", "D:\\Test\\chromedriver-win64\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public int idCreated = generateNumber();
    public String emailCreated = generateEmail();

    public void createUser() {
        driver.get(url);
        driver.findElement(By.xpath("//*[@id=\"register\"]")).click();
        driver.findElement(By.id("register_username")).sendKeys("TESTRest" + idCreated);
        driver.findElement(By.id("register_name")).sendKeys("TESTRest" + idCreated);
        driver.findElement(By.id("register_email")).sendKeys(emailCreated);
        driver.findElement(By.id("register_password")).sendKeys("Test1234");
        driver.findElement(By.id("register_password_confirmed")).sendKeys("Test1234");
        driver.findElement(By.xpath("//button[@ type='submit']")).click();
    }

    public String generateEmail() {
        return "TESTRest" + idCreated + "@yopmail.com";
    }

    public int generateNumber() {
        return new Random().nextInt(9999);
    }

    public void viewUserMethod() {
        driver.get("http://lib.academiatestarii.ro/");
        driver.findElement(By.xpath("//*[@id=\"login\"]")).click();
        driver.findElement(By.id("login_email")).sendKeys(emailCreated);
        driver.findElement(By.id("login_password")).sendKeys("Test1234");
        driver.findElement(By.xpath("//*[@id=\"login\"]/span")).click();
    }

    /*public void createAuthor(){
        driver.get(url);
        driver.findElement(By.xpath("//*[@id=\"login\"]")).click();
        driver.findElement(By.id("login_email")).sendKeys(emailCreated);
        driver.findElement(By.id("login_password")).sendKeys("Test1234");
        driver.findElement(By.className("mat-button-wrapper")).click();
        //driver.findElement(By.xpath("//*[@id=\"authors\"]")).click();
    }*/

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
    String generatedBook = generateBook();
    String generatedAuthor = generateAuthor();
    public void createBook() {

        given() // setul de conditii
                .baseUri("http://104.199.88.84/api/v1/books" + "TESTRest" + idCreated)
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
    @Test
    public String generateAuthor(){
        return firstName + secondName;
    }
}

