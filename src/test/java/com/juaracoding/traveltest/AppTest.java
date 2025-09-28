package com.juaracoding.traveltest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class AppTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // Inisialisasi driver 
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.get("https://demo.guru99.com/test/newtours/register.php");
    }

    @Test
    public void registerUserTest()throws InterruptedException {
        String username = "syofatest123";
        // Input data pada form registrasi
        driver.findElement(By.name("firstName")).sendKeys("Muhammad");
        Thread.sleep(1000);
        driver.findElement(By.name("lastName")).sendKeys("Musyofa");
        Thread.sleep(1000);
        driver.findElement(By.name("phone")).sendKeys("08123456789");
        Thread.sleep(1000);
        driver.findElement(By.name("userName")).sendKeys("syofa@gmail.com");
        Thread.sleep(1000);

        driver.findElement(By.name("address1")).sendKeys("Jl. Testing Automation");
        Thread.sleep(1000);
        driver.findElement(By.name("city")).sendKeys("Jakarta");
        Thread.sleep(1000);
        driver.findElement(By.name("state")).sendKeys("DKI");
        Thread.sleep(1000);
        driver.findElement(By.name("postalCode")).sendKeys("12345");
        Thread.sleep(1000);

        // Pilih negara (jika tidak di-set default)
        WebElement countryDropdown = driver.findElement(By.name("country"));
        countryDropdown.sendKeys("INDONESIA");
        Thread.sleep(1000);

        // Input username dan password
        driver.findElement(By.name("email")).sendKeys(username);
        Thread.sleep(1000);
        driver.findElement(By.name("password")).sendKeys("password123");
        Thread.sleep(1000);
        driver.findElement(By.name("confirmPassword")).sendKeys("password123");
        Thread.sleep(1000);

        // Submit form
        driver.findElement(By.name("submit")).click();
        Thread.sleep(1500);

        // Validasi hasil registrasi
        WebElement confirmationMessage = driver.findElement(By.xpath("//b[contains(text(),'Dear')]"));
WebElement usernameNote = driver.findElement(By.xpath("//b[contains(text(),'Note:')]"));

System.out.println("Confirmation Message: " + confirmationMessage.getText());
System.out.println("Username Note: " + usernameNote.getText());

// Validasi berdasarkan nama
Assert.assertTrue(confirmationMessage.getText().contains("Muhammad Musyofa"),
    "Nama tidak sesuai dalam pesan 'Dear'");

// Validasi berdasarkan username
Assert.assertTrue(usernameNote.getText().contains(username),
    "Username tidak sesuai pada catatan 'Note:'");

    }
    
     @AfterMethod
        public void tearDown() {
        driver.quit();
    
        
    }
}