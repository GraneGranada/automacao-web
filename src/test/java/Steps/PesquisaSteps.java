package Steps;

import elementos.ElementosCadastro;
import elementos.ElementosNetshoes;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import metodos.Metodos;

import static org.junit.Assert.assertEquals;

public class PesquisaSteps {

    Metodos metodos = new Metodos();
    ElementosNetshoes elementosCadastro = new ElementosNetshoes();

    @Before
    public void before() {
        metodos.navegadorManager();
    }

    @After
    public void after() {
       // metodos.fecharNavegador();
    }

    @Given("que eu acesse o site da {string}")
    public void que_eu_acesse_o_site_da(String url) {
        metodos.abrirNavegador(url);
    }
    @When("eu pesquisar por um item")
    public void eu_pesquisar_por_um_item() {
        metodos.clicar(elementosCadastro.campoPesquisa);
        metodos.escrever("camisa santos", elementosCadastro.campoPesquisa);
        metodos.clicar(elementosCadastro.botaoPesquisar);
        metodos.fecharNavegador();
    }
    /*
    @When("clicar no item encontrado")
    public void clicar_no_item_encontrado() {
        metodos.scroll(0, 500);
        metodos.clicar(elementosCadastro.camisaSantos);
    }

    @Then("eu devo ver as informações do item")
    public void eu_devo_ver_as_informações_do_item() {
        assertEquals(
                "Camisa Santos III 26/27 s/n Torcedor Umbro Masculina - Preto+Branco",
                metodos.lerTexto(elementosCadastro.tituloProduto).trim()
        );
    }
    */

}
