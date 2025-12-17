#### Для запуска тестов необходимо склонировать репозиторий командой:

git clone https://github.com/xRay1337/wikipedia.git

и перейти в корень проекта.

#### Для запуска всех автотестов сайта, необходимо воспользоваться командой:

mvn clean test -Dtest=WikipediaWebTests

либо запустить конкретные тесты командами:

mvn clean test -Dtest=WikipediaWebTests#testMainPageLoads

mvn clean test -Dtest=WikipediaWebTests#testSearchArticle

mvn clean test -Dtest=WikipediaWebTests#testSwitchToEnglish

mvn clean test -Dtest=WikipediaWebTests#testPrivacyPolicyLink

#### Для запуска* всех автотестов мобильного приложения, необходимо воспользоваться командой:

mvn clean test -Dtest=WikipediaMobileTests

либо запустить конкретные тесты командами:

mvn clean test -Dtest=WikipediaMobileTests#testSearchArticleAndVerifyTitle

mvn clean test -Dtest=WikipediaMobileTests#testArticleScrollingAndElements

mvn clean test -Dtest=WikipediaMobileTests#testSearchMultipleArticles

mvn clean test -Dtest=WikipediaMobileTests#testAppNavigationTabs

*Прежде чем запускать тесты мобильного приложения, необходимо настроить окружение, 
как описано в итоговой работе: 

Этап 2 - Автотесты мобильного приложения -> Настройка окружения