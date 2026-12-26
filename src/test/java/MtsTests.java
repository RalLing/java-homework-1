import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MtsTests {
    private WebDriver driver;
    private WebDriverWait wait;

    private final By confirmRegionButton = By.xpath(
            "//button[contains(normalize-space(), 'Да, всё верно') or contains(normalize-space(), 'Да, верно') or contains(normalize-space(), 'Подтвердить')]"
    );
    private final By acceptCookiesButton = By.xpath(
            "//button[contains(normalize-space(), 'Принять') or contains(normalize-space(), 'Согласен') or contains(normalize-space(), 'Хорошо') or contains(normalize-space(), 'Ок')]"
    );
    private final By mostNeededHeader = By.xpath("(//h2[contains(normalize-space(), 'Самое нужное')])[1]");
    private final By mostNeededIcons = By.xpath(
            "//h2[contains(normalize-space(), 'Самое нужное')]/ancestor::*[.//h4[contains(normalize-space(), 'Личный кабинет')]][1]//a//*[self::img or local-name()='svg'] | " +
                    "//h2[contains(normalize-space(), 'Самое нужное')]/ancestor::*[.//h4[contains(normalize-space(), 'Личный кабинет')]][1]//h4/following-sibling::*[self::img or local-name()='svg']"
    );
    private final By esimCard = By.xpath("//*[normalize-space()='Перейти на eSIM']");

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://mts.ru");

        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
        try {
            shortWait.until(ExpectedConditions.elementToBeClickable(confirmRegionButton)).click();
        } catch (Exception ignored) {
        }
        try {
            shortWait.until(ExpectedConditions.elementToBeClickable(acceptCookiesButton)).click();
        } catch (Exception ignored) {
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    @DisplayName("1. Проверка заголовка блока «Самое нужное»")
    public void checkMostNeededBlockTitle() {
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(mostNeededHeader));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", header);
        String actualTitle = header.getText().trim();

        assertTrue(actualTitle.contains("Самое нужное"),
                "Ожидался заголовок «Самое нужное», но получено: " + actualTitle);
    }

    @Test
    @DisplayName("2. Проверка отображения иконок всех услуг в блоке «Самое нужное»")
    public void checkMostNeededIconsDisplayed() {
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(mostNeededHeader));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", header);

        List<WebElement> icons = driver.findElements(mostNeededIcons);
        assertFalse(icons.isEmpty(), "В блоке «Самое нужное» не найдены иконки услуг");

        for (WebElement icon : icons) {
            assertTrue(icon.isDisplayed(), "Одна из иконок услуг в блоке «Самое нужное» не отображается");
        }
    }

    @Test
    @DisplayName("3. Проверка перехода на страницу eSIM при нажатии на карточку «Перейти на eSIM»")
    public void checkNavigationToEsimPage() {
        String originalWindow = driver.getWindowHandle();

        WebElement card = wait.until(ExpectedConditions.presenceOfElementLocated(esimCard));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", card);

        List<WebElement> parentLinks = card.findElements(By.xpath("./ancestor-or-self::a[1]"));
        WebElement target = parentLinks.isEmpty() ? card : parentLinks.get(0);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", target);

        if (driver.getWindowHandles().size() > 1) {
            for (String handle : driver.getWindowHandles()) {
                if (!handle.equals(originalWindow)) {
                    driver.switchTo().window(handle);
                    break;
                }
            }
        }

        wait.until(ExpectedConditions.urlContains("esim"));

        String currentUrl = driver.getCurrentUrl().toLowerCase();
        assertTrue(currentUrl.contains("esim"),
                "Ожидался переход на страницу eSIM, но текущий URL: " + currentUrl);
    }

    @Test
    @DisplayName("4. Поиск услуги «Безлимит на такси за границей» по запросу «Безлимиты»")
    public void checkSearchForUnlimitedTaxiService() {
        wait.until(d -> Boolean.TRUE.equals(((JavascriptExecutor) d).executeScript(
                "function queryAllDeep(root) {" +
                        "  let nodes = Array.from(root.querySelectorAll('*'));" +
                        "  nodes.forEach(n => { if (n.shadowRoot) nodes = nodes.concat(queryAllDeep(n.shadowRoot)); });" +
                        "  return nodes;" +
                        "}" +
                        "const all = queryAllDeep(document);" +
                        "const inp = all.find(el => {" +
                        "  const tag = el.tagName.toLowerCase();" +
                        "  if (tag !== 'input' && tag !== 'textarea' && el.getAttribute('contenteditable') !== 'true') return false;" +
                        "  const r = el.getBoundingClientRect();" +
                        "  return el.type !== 'hidden' && r.width > 80 && r.height > 15;" +
                        "});" +
                        "if (inp) { inp.focus(); return true; }" +
                        "const searchBtn = all.find(el => {" +
                        "  const r = el.getBoundingClientRect();" +
                        "  const attr = ((el.getAttribute('aria-label') || '') + ' ' + (el.getAttribute('data-testid') || '') + ' ' + (el.className || '')).toLowerCase();" +
                        "  return r.top >= 0 && r.top < 150 && r.width > 10 && r.width < 100 && (attr.includes('search') || attr.includes('поиск'));" +
                        "});" +
                        "if (searchBtn) searchBtn.click();" +
                        "return false;"
        )));

        new Actions(driver)
                .sendKeys("Безлимиты")
                .pause(Duration.ofMillis(1000))
                .sendKeys(Keys.ENTER)
                .perform();

        boolean isServiceFound = wait.until(d -> Boolean.TRUE.equals(((JavascriptExecutor) d).executeScript(
                "function getTextDeep(root) {" +
                        "  let text = root.innerText || root.textContent || '';" +
                        "  Array.from(root.querySelectorAll('*')).forEach(n => {" +
                        "    if (n.shadowRoot) text += ' ' + getTextDeep(n.shadowRoot);" +
                        "  });" +
                        "  return text;" +
                        "}" +
                        "return getTextDeep(document.body).includes(arguments[0]);",
                "Безлимит на такси за границей"
        )));

        assertTrue(isServiceFound, "Услуга «Безлимит на такси за границей» не найдена в результатах поиска");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
