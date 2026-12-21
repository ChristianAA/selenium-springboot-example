package com.example.selenium.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.springframework.stereotype.Component;

@Component
public class SearchPage implements BasePage {

    @FindBy(how = How.CSS, using = "textarea[name='q']")
    private WebElement searchInput;

    public void inputSearch(String search){
        searchInput.sendKeys(search);
    }

    public void pressSearchButton(){
        searchInput.submit();
    }
}