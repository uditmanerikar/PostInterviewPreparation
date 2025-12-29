package org.example.PageObjects;

import org.example.TestBase.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
    super(driver);
    }
    @FindBy (xpath = "//h1[@class=\"heading\"]")
    WebElement HeaderText;

    @FindBy(xpath = "//a[@href]")
    private List<WebElement> l;

    public String  gettext() {
        String text = HeaderText.getText();
        return text;
    }
    public  int  getsize(){
        int size=l.size();
        return size;
    }

    public void clickmenu(String ButtonToBeClicked){
        for(WebElement e:l){
            if(e.getText().equals(ButtonToBeClicked)){
                e.click();
                break;
            }
        }
    }
    public void clickByIndex(int index){
        l.get(index).click();
    }

}
