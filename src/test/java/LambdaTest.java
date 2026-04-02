import com.codeborne.selenide.Condition;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selectors.withText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static io.qameta.allure.Allure.step;
import static org.openqa.selenium.By.linkText;

public class LambdaTest {

    private static final String mainPage = "https://github.com";
    private static final String repository = "SETDAD/Issue-test-rep-HW8";
    private static final String issueName = "TestIssue";


    @Test
    @DisplayName("Проверка названия Issue с помощью Lambda шагов")
    public void checkingIssueNameUsingLambdaSteps() {
        SelenideLogger.addListener("allure", new AllureSelenide());

        step("Открыть главную страницу" + mainPage, () -> {
            open(mainPage);
        });

        step("Выполнить поиск репозитория " + repository, () -> {
            $(".header-search-button").click();
            $("#query-builder-test").sendKeys(repository);
            $("#query-builder-test").submit();
        });

        step("Перейти в раздел Issues", () -> {
            $(linkText(repository)).click();
            $("#issues-tab").click();
        });

        step("Проверка текста issue: " + issueName, () -> {
            $(withText(issueName)).should(Condition.exist);
        });

    }
}