Feature: Авторизация в Swag Labs
  Scenario: Успешный вход пользователя
Given Открыть страницу Swag Labs
    When Ввод логина "standard_user"
    And Ввод пароля "secret_sauce"
    Then product Page is opened