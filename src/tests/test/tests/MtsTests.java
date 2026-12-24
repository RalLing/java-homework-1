package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.MtsMainPage;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("UI-автотесты сайта МТС (mts.ru)")
@Feature("Главная страница и поиск")
public class MtsTests {
    private WebDriver driver;
    private MtsMainPage mainPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        mainPage = new MtsMainPage(driver);
        mainPage.open();

        // Закрыть баннер региона и cookies
        mainPage.closePopupsIfPresent();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    @Story("Блок «Самое нужное»")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("1. Проверка заголовка блока «Самое нужное»")
    @Description("Проверка наличия и корректности текста заголовка блока «Самое нужное» на главной странице МТС")
    public void checkMostNeededBlockTitle() {
        String actualTitle = mainPage.getMostNeededTitleText();
        assertTrue(actualTitle.contains("Самое нужное"),
                "Ожидался заголовок «Самое нужное», но получено: " + actualTitle);
    }

    @Test
    @Story("Блок «Самое нужное»")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("2. Проверка отображения иконок всех услуг в блоке «Самое нужное»")
    @Description("Проверка, что все иконки карточек услуг в блоке «Самое нужное» видимы пользователю")
    public void checkMostNeededIconsDisplayed() {
        List<WebElement> icons = mainPage.getMostNeededIcons();
        assertFalse(icons.isEmpty(), "В блоке «Самое нужное» не найдены иконки услуг");

        for (WebElement icon : icons) {
            assertTrue(icon.isDisplayed(), "Одна из иконок услуг в блоке «Самое нужное» не отображается");
        }
    }

    @Test
    @Story("Блок «Самое нужное»")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("3. Проверка перехода на страницу eSIM при нажатии на карточку «Перейти на eSIM»")
    @Description("Проверка навигации на страницу eSIM по клику на карточку «Перейти на eSIM»")
    public void checkNavigationToEsimPage() {
        String originalWindow = driver.getWindowHandle();
        mainPage.clickEsimCard();

        if (driver.getWindowHandles().size() > 1) {
            for (String handle : driver.getWindowHandles()) {
                if (!handle.equals(originalWindow)) {
                    driver.switchTo().window(handle);
                    break;
                }
            }
        }

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("esim"));

        String currentUrl = driver.getCurrentUrl().toLowerCase();
        assertTrue(currentUrl.contains("esim"),
                "Ожидался переход на страницу eSIM, но текущий URL: " + currentUrl);
    }

    @Test
    @Story("Поиск по сайту")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("4. Поиск услуги «Безлимит на такси за границей» по запросу «Безлимиты»")
    @Description("Проверка поиска по слову «Безлимиты» и наличия услуги «Безлимит на такси за границей» в результатах")
    public void checkSearchForUnlimitedTaxiService() {
        mainPage.searchFor("Безлимиты");

        boolean isServiceFound = mainPage.isServiceDisplayedInSearchResults("Безлимит на такси за границей");
        assertTrue(isServiceFound, "Услуга «Безлимит на такси за границей» не найдена в результатах поиска");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
