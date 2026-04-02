import com.codeborne.selenide.Condition;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selectors.withText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static org.openqa.selenium.By.linkText;

public class WebSteps {

    @Step("Открыть главную страницу {mainPage}")
    public void openMainPage(String mainPage) {
        open(mainPage);
    }

    @Step("Выполнить поиск репозитория {repo}")
    public void searchForRepository(String repo) {
        $(".header-search-button").click();
        $("#query-builder-test").sendKeys(repo);
        $("#query-builder-test").submit();
    }

    @Step("Кликнуть на репозиторий {repo}")
    public void clickOnRepositoryLink(String repo) {
        $(linkText(repo)).click();

    }

    @Step("Перейти в раздел Issues")
    public void openIssuesTab() {
        $("#issues-tab").click();
    }

    @Step("Проверка текста issue: {issueName}")
    public void shouldFindIssueExistence(String issueName) {
        $(withText(issueName)).should(Condition.exist);
    }
}