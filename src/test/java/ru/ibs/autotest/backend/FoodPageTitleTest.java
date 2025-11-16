package ru.ibs.autotest.backend;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class FoodPageTitleTest {

    @BeforeAll
    static void setup() {
        Configuration.baseUrl = "http://localhost:8080";
        Configuration.browserSize = "1200x900";
    }

    @Test
    @DisplayName("Проверка заголовка \"QualIT\" на странице /food")
    void navbarBrandShouldBeQualIT() {
        open("/food");
        $("a.navbar-brand").shouldBe(visible).shouldHave(text("QualIT"));
    }
}
