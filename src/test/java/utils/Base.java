package utils;

import PageObjects.LoginAsAdmin;
import PageObjects.RegisterUser;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Base {

    BrowserFactory browserFactory = new BrowserFactory();
    final WebDriver driver = browserFactory.startBrowser("chrome", "https://ndosisimplifiedautomation.vercel.app/#practice");
    public RegisterUser registerUser = PageFactory.initElements(driver, RegisterUser.class);
    public LoginAsAdmin loginAsAdmin = PageFactory.initElements(driver, LoginAsAdmin.class);
}

