package Steps;

import elementos.ElementosCadastro;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import metodos.Metodos;

import static org.junit.Assert.assertEquals;

public class cadastroSteps {

    Metodos metodos = new Metodos();
    ElementosCadastro elementosCadastro = new ElementosCadastro();

    @Before
    public void before() {
        metodos.navegadorManager();
    }

    @Given("que eu acesse o site de demonstração")
    public void que_eu_acesse_o_site_de_demonstracao() {
        metodos.abrirNavegador("https://demo.automationtesting.in/Register.html");
    }


    @When("eu preencher o formulario de cadastro")
    public void eu_preencher_o_formulario_de_cadastro() {

        metodos.escrever("John", elementosCadastro.campoFirstName);
        metodos.escrever("Doe", elementosCadastro.campoLastName);
        metodos.escrever("john.doe@example.com", elementosCadastro.campoEmail);
        metodos.escrever("1234567890", elementosCadastro.campoPhone);
        metodos.clicar(elementosCadastro.campoGender);
        metodos.scroll(0, 500);
        metodos.clicar(elementosCadastro.campoCountry);

    }
    @When("clicar no botao de submit")
    public void clicar_no_botao_de_submit() {
        metodos.scroll(0, 1000);
        metodos.clicar(elementosCadastro.botaoSubmit);

    }
    @Then("eu devo ver a mensagem de sucesso")
    public void eu_devo_ver_a_mensagem_de_sucesso() {
        String esperado = "TEXTO_EXATO_DA_MENSAGEM";
        String atual = metodos.lerTexto(elementosCadastro.mensagemSucesso);

        assertEquals(esperado, atual);



        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
}
