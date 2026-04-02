import com.codeborne.selenide.Condition;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selectors.withText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static org.openqa.selenium.By.linkText;

public class SelenideTest {

    @Test
    @DisplayName("Проверка названия Issue в репозитории")
    public void checkingIssueNameInRepository() {
        SelenideLogger.addListener("allure", new AllureSelenide());
        open("https://github.com");


        $(".header-search-button").click();
        $("#query-builder-test").sendKeys("SETDAD/Issue-test-rep-HW8");
        $("#query-builder-test").submit();

        $(linkText("SETDAD/Issue-test-rep-HW8")).click();
        $("#issues-tab").click();
        $(withText("TestIssue")).should(Condition.exist);
    }
}