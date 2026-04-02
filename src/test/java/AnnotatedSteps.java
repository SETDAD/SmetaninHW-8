import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class AnnotatedSteps {

    private static final String mainPage = "https://github.com";
    private static final String repository = "SETDAD/Issue-test-rep-HW8";
    private static final String issueName = "TestIssue";

    @Test
    @DisplayName("Проверка названия Issue используя шаги с аннтоацией @Step")
    public void checkingIssueNameWithAnnotatedSteps() {
        SelenideLogger.addListener("allure", new AllureSelenide());
        WebSteps steps = new WebSteps();
        steps.openMainPage(mainPage);
        steps.searchForRepository(repository);
        steps.clickOnRepositoryLink(repository);
        steps.openIssuesTab();
        steps.shouldFindIssueExistence(issueName);
    }
}