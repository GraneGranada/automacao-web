package elementos;

import org.openqa.selenium.By;

public class ElementosCadastro {

    public By campoFirstName = By.xpath("//input[@placeholder='First Name']");

    public By campoLastName = By.xpath("//input[@placeholder='Last Name']");

    public By campoEmail = By.xpath("//input[@type='email']");

    public By campoPhone = By.xpath("//input[@type='tel']");

    public By campoGender = By.xpath("//*[@id=\"basicBootstrapForm\"]/div[5]/div/label[1]/input");

    public By campoHobbies = By.xpath("//input[@value='Cricket']");

    public By campoCountry = By.xpath("//*[@id=\"select2-country-container\"]");

    public By dateOfBirth = By.xpath("//input[@id='datepicker']");

    public By campoState = By.xpath("//select[@id='state']");

    public By campoCity = By.xpath("//select[@id='city']");

    public By yearOfBirth = By.xpath("//select[@id='yearbox']/option[3]");

    public By monthOfBirth = By.xpath("//select[@id='monthbox']/option[3]");

    public By dayOfBirth = By.xpath("//select[@id='daybox']/option[3]");

    public By campoPassword = By.xpath("//input[@id='firstpassword']");

    public By campoConfirmPassword = By.xpath("//input[@id='secondpassword']");

    public By botaoSubmit = By.xpath("//button[@type='submit']");

    public By botaoRefresh = By.xpath("//button[@id='Button1']");

    public By mensagemSucesso = By.cssSelector("SELETOR_REAL_DA_MENSAGEM");

}


