@testes
Feature: Cadastro de usuario
  Eu como usuario
  Quero me cadastrar no site de demonstração
  Para validar minhas informacoes

  @Cadastro
  Scenario: rio: Cadastro de usuario com sucesso
    Given que eu acesse o site de demonstração
    When eu preencher o formulario de cadastro
    And clicar no botao de submit
    Then eu devo ver a mensagem de sucesso