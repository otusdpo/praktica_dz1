package steps;

import context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.CatalogPage;
import pages.CoursePage;
import com.google.inject.Inject;
import java.time.Duration;
import java.util.*;

public class CatalogSteps {

    private TestContext context;
    @Inject
    public CatalogSteps(TestContext context) {
        this.context = context;
    }

    @When("Я ищу курс с названием {string}")
    public void searchAndClickCourse(String courseName) {
        if (context.catalogPage == null) {
            context.catalogPage = new CatalogPage(context.driver);
        }
        context.catalogPage.open();
        context.catalogPage.clickCourseByName(courseName);
    }

    @Then("Я вижу, что заголовок открытой страницы содержит {string}")
    public void checkPageTitle(String expectedTitle) {
        CoursePage coursePage = new CoursePage(context.driver);
        String header = coursePage.getPageHeader();
        Assertions.assertTrue(header.contains(expectedTitle),
                "Заголовок '" + header + "' не содержит '" + expectedTitle + "'");
    }

    @When("Я ищу курсы, стартующие {string} или позже")
    public void filterCoursesByDate(String dateString) {
    }

    @Then("Я выводы найденные курсы в консоль")
    public void printCourses() {
    }

    @When("Я перехожу в меню {string} -> {string}")
    public void navigateToSubCategory(String menuName, String subCategoryName) {
        WebDriverWait wait = new WebDriverWait(context.driver, Duration.ofSeconds(10));
        try {
            WebElement subItem = context.driver.findElement(By.xpath("//a[contains(text(), '" + subCategoryName + "')]"));
            ((JavascriptExecutor) context.driver).executeScript("arguments[0].click();", subItem);
        } catch (Exception e) {
            WebElement menu = context.driver.findElement(By.xpath("//*[contains(text(), '" + menuName + "')]"));
            String mouseOverScript = "if(document.createEvent){var evObj = document.createEvent('MouseEvents');evObj.initEvent('mouseover', true, false); arguments[0].dispatchEvent(evObj);} else if(document.createEventObject) { arguments[0].fireEvent('onmouseover');}";
            ((JavascriptExecutor) context.driver).executeScript(mouseOverScript, menu);
            WebElement subItem = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//a[contains(text(), '" + subCategoryName + "')]")));
            ((JavascriptExecutor) context.driver).executeScript("arguments[0].click();", subItem);
        }
    }

    @Then("Я нахожу самый дорогой и самый дешевый курс и вывожу их в консоль")
    public void findMinMaxPriceCourses() {
        WebDriverWait wait = new WebDriverWait(context.driver, Duration.ofSeconds(10));

        By cardsLocator = By.xpath("//a[contains(@href, '/lessons/')]");
        wait.until(ExpectedConditions.presenceOfElementLocated(cardsLocator));

        List<WebElement> cards = context.driver.findElements(cardsLocator);
        System.out.println("Найдено всего карточек: " + cards.size());

        List<CoursePrice> prices = new ArrayList<>();

        for (WebElement card : cards) {
            try {
                String fullText = card.getAttribute("textContent").trim();

                String title = fullText.split("\n")[0].trim();
                if (title.length() > 50) title = title.substring(0, 50) + "..."; // Обрезаем длинные

                int price = -1;

                if (fullText.toLowerCase().contains("бесплатно")) {
                    price = 0;
                } else if (fullText.contains("₽")) {
                    String clean = fullText.replaceAll("[^0-9]", "");
                    if (!clean.isEmpty()) {
                        try {
                            price = Integer.parseInt(clean);
                        } catch (NumberFormatException nfe) {
                        }
                    }
                }

                if (price != -1) {
                    System.out.println("Найден курс: [" + title + "] Цена: " + price);
                    prices.add(new CoursePrice(title, price));
                } else {
                }

            } catch (Exception e) {
            }
        }

        if (prices.isEmpty()) {
            System.out.println("ВНИМАНИЕ: Цены не найдены. Возможно, раздел содержит только вебинары без цен.");
            return;
        }

        CoursePrice max = prices.stream().max(Comparator.comparingInt(CoursePrice::getPrice)).orElseThrow();
        CoursePrice min = prices.stream().min(Comparator.comparingInt(CoursePrice::getPrice)).orElseThrow();

        System.out.println("--------------------------------------------------");
        System.out.println("САМЫЙ ДОРОГОЙ: " + max.title + " (" + max.price + " ₽)");
        System.out.println("САМЫЙ ДЕШЕВЫЙ: " + min.title + " (" + min.price + " ₽)");
        System.out.println("--------------------------------------------------");
    }

    static class CoursePrice {
        String title;
        int price;
        public CoursePrice(String t, int p) { title = t; price = p; }
        public int getPrice() { return price; }
    }
}