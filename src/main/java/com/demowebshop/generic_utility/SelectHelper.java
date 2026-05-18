package com.demowebshop.generic_utility;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SelectHelper {

	public Select sel;
	public SelectHelper(WebElement dropDownElement)
	{
		this.sel=new Select(dropDownElement);
	}
	//selection methods
	public void selectOptionsFromDropDown(int indexNo) {
		sel.selectByIndex(indexNo);
	}
	public void selectOptionsFromDropDown(String valueAttribute) {
		sel.selectByValue(valueAttribute);
	}
	public void selectOptionsFromDropDownByText(String visibleText) {
		sel.selectByVisibleText(visibleText);
	}
	public void selectOptionsFromDropDownByPartialText(String valueAttribute) {
		sel.selectByContainsVisibleText(valueAttribute);
	}
	//de-selectionMethods
	public void deselectOptionsFromDropDown(int indexNo) {
		sel.deselectByIndex(indexNo);
	}
	public void deselectOptionsFromDropDown(String valueAttribute) {
		sel.deselectByValue(valueAttribute);
	}
	public void deselectOptionsFromDropDownByText(String visibleText) {
		sel.deselectByVisibleText(visibleText);
	}
	public void deselectOptionsFromDropDownByPartialText(String visibleText) {
		sel.deSelectByContainsVisibleText(visibleText);
	}
	public void deselectAllOptions()
	{
		sel.deselectAll();
	}
	//all options
	public void fetchAllOptiosInDropDown()
	{
		List<WebElement> options = sel.getOptions();
		for(WebElement webElement:options) {
			System.out.println(webElement.getText());
		}
	}
	//all selected options
	public void fetchAllSelectedOptiosInDropDown()
	{
		List<WebElement> options = sel.getAllSelectedOptions();
		for(WebElement webElement:options) {
			System.out.println(webElement.getText());
		}
	}
	//multiple verification
	public boolean checkForMultiSelectDropDown()
	{
	 return	sel.isMultiple();
	}
}
