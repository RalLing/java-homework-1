package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MtsMainPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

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

    public MtsMainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Открыть главную страницу сайта МТС (https://mts.ru)")
    public void open() {
        driver.get("https://mts.ru");
    }

    @Step("Закрыть всплывающие окна подтверждения города и согласия на cookies")
    public void closePopupsIfPresent() {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
        try {
            shortWait.until(ExpectedConditions.elementToBeClickable(confirmRegionButton)).click();
        } catch (Exception ignored) {
        }
        try {
            shortWait.until(ExpectedConditions.elementToBeClickable(acceptCookiesButton)).click();
        } catch (Exception ignored) {
        }
    }

    @Step("Получить текст заголовка блока «Самое нужное»")
    public String getMostNeededTitleText() {
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(mostNeededHeader));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", header);
        return header.getText().trim();
    }

    @Step("Получить список всех иконок услуг в блоке «Самое нужное»")
    public List<WebElement> getMostNeededIcons() {
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(mostNeededHeader));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", header);
        return driver.findElements(mostNeededIcons);
    }

    @Step("Нажать на карточку «Перейти на eSIM»")
    public void clickEsimCard() {
        WebElement card = wait.until(ExpectedConditions.presenceOfElementLocated(esimCard));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", card);

        List<WebElement> parentLinks = card.findElements(By.xpath("./ancestor-or-self::a[1]"));
        WebElement target = parentLinks.isEmpty() ? card : parentLinks.get(0);

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", target);
    }

    @Step("Ввести в строку поиска запрос: «{query}»")
    public void searchFor(String query) {
        // В цикле ожидания проверяем, открыто ли поле; если нет — кликаем по лупе, пока поле не появится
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
                .sendKeys(query)
                .pause(Duration.ofMillis(1000))
                .sendKeys(Keys.ENTER)
                .perform();
    }


    @Step("Проверить, что в результатах поиска найдена услуга «{serviceName}»")
    public boolean isServiceDisplayedInSearchResults(String serviceName) {
        return wait.until(d -> Boolean.TRUE.equals(((JavascriptExecutor) d).executeScript(
                "function getTextDeep(root) {" +
                        "  let text = root.innerText || root.textContent || '';" +
                        "  Array.from(root.querySelectorAll('*')).forEach(n => {" +
                        "    if (n.shadowRoot) text += ' ' + getTextDeep(n.shadowRoot);" +
                        "  });" +
                        "  return text;" +
                        "}" +
                        "return getTextDeep(document.body).includes(arguments[0]);",
                serviceName
        )));
    }
}
