package main;

import com.google.inject.Inject;
import extensions.UIExtension;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.CatalogPage;
import pages.CoursePage;
import pages.MainPage;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@ExtendWith(UIExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CourseCatalogTest {

    @Inject private WebDriver driver;
    @Inject private CatalogPage catalogPage;
    @Inject private CoursePage coursePage;
    @Inject private MainPage mainPage;

    @Order(1)
    @ParameterizedTest
    @ValueSource(strings = {"Java QA Engineer. Basic", "C# Developer"})
    public void scenario1_findCourseByName(String courseName) {
        catalogPage.open();
        coursePage = catalogPage.clickCourseByName(courseName);
        Assertions.assertTrue(coursePage.getPageHeader().contains(courseName));
    }

    @Order(2)
    @Test
    public void scenario2_earliestLatestCourses() {
        catalogPage.open();

        List<String> rawHtmls = catalogPage.getCoursesHtml();
        System.out.println("Обработано карточек: " + rawHtmls.size());

        List<CourseData> courses = rawHtmls.stream()
                .map(this::parseCourseFromHtml)
                .filter(Objects::nonNull)
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Уникальных курсов с датами: " + courses.size());
        Assertions.assertFalse(courses.isEmpty(), "Список курсов пуст");

        LocalDate minDate = courses.stream()
                .map(CourseData::getDate)
                .reduce((d1, d2) -> d1.isBefore(d2) ? d1 : d2)
                .orElseThrow();

        LocalDate maxDate = courses.stream()
                .map(CourseData::getDate)
                .reduce((d1, d2) -> d1.isAfter(d2) ? d1 : d2)
                .orElseThrow();

        System.out.println("--- САМЫЕ РАННИЕ (" + minDate + ") ---");
        List<CourseData> earliestList = courses.stream()
                .filter(c -> c.getDate().equals(minDate))
                .collect(Collectors.toList());
        earliestList.forEach(this::verifyAndPrint);

        System.out.println("--- САМЫЕ ПОЗДНИЕ (" + maxDate + ") ---");
        List<CourseData> latestList = courses.stream()
                .filter(c -> c.getDate().equals(maxDate))
                .collect(Collectors.toList());
        latestList.forEach(this::verifyAndPrint);

        Assertions.assertFalse(earliestList.isEmpty());
        Assertions.assertFalse(latestList.isEmpty());
    }

    @Order(3)
    @Test
    public void scenario3_randomCategoryTest() {
        mainPage.open().hoverLearningMenu().clickRandomCategory();
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.urlContains("catalog"));
        Assertions.assertTrue(driver.getCurrentUrl().contains("catalog"));
    }

    private CourseData parseCourseFromHtml(String html) {
        Document doc = Jsoup.parse(html);
        String title = doc.select("h6, div[class*='title']").text();

        String dateText = "";
        var dateEl = doc.select("div:matches(\\d+\\s+[а-яА-Я]+)").last();
        if (dateEl != null) dateText = dateEl.text();

        LocalDate date = parseDateString(dateText);
        // Если даты нет или названия нет - это не целевая карточка
        if (date == null || title.isEmpty()) return null;

        return new CourseData(title, date);
    }

    private LocalDate parseDateString(String text) {
        // Регулярка для "15 января, 2026" (с запятой и без)
        Matcher m = Pattern.compile("(\\d{1,2})\\s+([а-яА-Я]+)(?:[,\\s]*(\\d{4}))?").matcher(text);
        if (m.find()) {
            String d = m.group(1);
            String mo = m.group(2);
            String y = m.group(3);
            if (y == null) {
                y = String.valueOf(LocalDate.now().getYear());
            }
            try {
                return LocalDate.parse(d + " " + mo + " " + y, DateTimeFormatter.ofPattern("d MMMM yyyy", new Locale("ru")));
            } catch (Exception e) { return null; }
        }
        return null;
    }

    private void verifyAndPrint(CourseData c) {
        System.out.println("- " + c.getTitle());
    }

    private static class CourseData {
        private final String title;
        private final LocalDate date;
        public CourseData(String t, LocalDate d) { this.title = t; this.date = d; }
        public String getTitle() { return title; }
        public LocalDate getDate() { return date; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            CourseData that = (CourseData) o;
            return Objects.equals(title, that.title) && Objects.equals(date, that.date);
        }

        @Override
        public int hashCode() {
            return Objects.hash(title, date);
        }
    }
}