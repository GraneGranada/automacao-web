@testes
Feature: Compras Netshoes
  Eu como usuario
  Quero realizar uma pesquisa no site da netshoes
  Para comprar itens

  @Pesquisa
  Scenario: Pesquisa de item
    Given que eu acesse o site da "https://www.netshoes.com.br/"
    When eu pesquisar por um item