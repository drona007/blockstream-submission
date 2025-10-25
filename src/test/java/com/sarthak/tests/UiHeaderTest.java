package com.sarthak.tests;

import com.sarthak.core.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class UiHeaderTest extends BaseTest {

    private static final String URL = "https://blockstream.info/block/000000000000000000076c036ff5119e5a5a74df77abf64203473364509f7732";

    @Test(priority = 1)
    public void transactionsHeader_shouldShow25OfTotal() {
        getDriver().get(URL);
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(20));
        WebElement header = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(., 'Transactions') and contains(., '25 of')]"))
        );
        String text = header.getText().trim();
        System.out.println("Transactions header: " + text);
        Assert.assertTrue(text.toLowerCase().contains("transactions") && text.contains("25 of"),
                "Unexpected header: " + text);
    }
}
