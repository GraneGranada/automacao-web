package metodos;

import io.cucumber.java.nl.Stel;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.drivers.Drivers;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Metodos extends Drivers {

    public void clicar(By elemento) {

        driver.findElement(elemento).click();
    }

    public void escrever(String texto, By elemento) {

        driver.findElement(elemento).sendKeys(texto);

    }

    public void abrirNavegador(String url) {
        driver.get("https://demo.automationtesting.in/Register.html");
    }


    public void navegadorManager (){
        boolean headless = false;
                WebDriverManager.chromedriver().setup();
        ChromeOptions chromeOptions = new ChromeOptions();
        if (headless) {
            chromeOptions.addArguments("--headless");
        }
        chromeOptions.addArguments("--start-maximized");
        driver = new ChromeDriver(chromeOptions);
        driver.get("https://demo.automationtesting.in/Register.html");
    }

    public void scroll(int n1, int n2) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy("+n1+","+n2+")");
    }

    public String lerTexto(By elemento) {
        return driver.findElement(elemento).getText();
    }

    public void fecharNavegador() {
        driver.quit();
    }

    /*@Test
    public void teste() {
        navegadorManager();
        abrirNavegador("https://demo.automationtesting.in/Register.html");
        fecharNavegador();
    }*/


}
