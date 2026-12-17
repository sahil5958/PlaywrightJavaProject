package com.example.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.microsoft.playwright.Page;

import com.example.base.BaseTest;
import com.example.constants.AppConstants;

public class HomePageTest extends BaseTest {

//	@Test
//	public void homePageTitleTest() {
//		String actualTitle = homePage.getHomePageTitle();
//		Assert.assertEquals(actualTitle, AppConstants.HOME_PAGE_TITLE);
//	}
	@Test
	public void homePageTitleTest() {

	    page.waitForFunction(
	        "() => document.title === 'Your Store'",
	        null,
	        new Page.WaitForFunctionOptions().setTimeout(30000)
	    );

	    String actualTitle = page.title();

	    System.out.println("Actual Title: " + actualTitle);

	    Assert.assertEquals(actualTitle, AppConstants.HOME_PAGE_TITLE);
	}

	@Test
	public void homePageURLTest() {
		String actualURL = homePage.getHomePageURL();
		Assert.assertEquals(actualURL, prop.getProperty("url"));
	}

	@DataProvider
	public Object[][] getProductData() {
		return new Object[][] {
				{ "Macbook" }, 
				{ "iMac" }, 
				{ "Samsung" }
		};
	}

	@Test(dataProvider = "getProductData")
	public void searchTest(String productName) throws InterruptedException {
		Thread.sleep(5000);
		String actualSearchHeader = homePage.doSearch(productName);
		Assert.assertEquals(actualSearchHeader, "Search - " + productName);
	}

}