Feature: JavaRush site

#Проверка открытия раздела Задачи на сайте javaRush (Комментарий оставил для коммита в ветку homework30)
Scenario: "Open tasks in JavaRush"
  When open page javaRush "https://javarush.com/"
  Then click the Tasks button
  Then enter text into the search field "Первая команда"
  Then click the Find button
  Then verify that the filter works

