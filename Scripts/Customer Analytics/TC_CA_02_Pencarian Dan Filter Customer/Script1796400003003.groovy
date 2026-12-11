import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

String email = 'stevanusimanuel@andima.co.id'
String password = '@CCR12345a'
String searchCustomer = 'PT'

WebUI.openBrowser('')

WebUI.navigateToUrl('https://andima-ccr.vercel.app/')

WebUI.waitForElementVisible(findTestObject('Common/input_email'), 15)

WebUI.setText(findTestObject('Common/input_email'), email)

WebUI.setText(findTestObject('Common/input_password'), password)

WebUI.click(findTestObject('Common/button_LOGIN'))

WebUI.waitForElementVisible(findTestObject('Common/card_FinanceModule'), 15)

WebUI.click(findTestObject('Common/card_FinanceModule'))

WebUI.waitForElementVisible(findTestObject('Common/nav_SalesOverview'), 15)

WebUI.click(findTestObject('Common/nav_CustomerAnalytics'))

WebUI.waitForElementVisible(findTestObject('Customer Analytics/input_SearchCustomer'), 10)

WebUI.setText(findTestObject('Customer Analytics/input_SearchCustomer'), searchCustomer)

WebUI.delay(1)

WebUI.verifyElementVisible(findTestObject('Customer Analytics/table_CustomerList'))

WebUI.clearText(findTestObject('Customer Analytics/input_SearchCustomer'))

WebUI.delay(1)

WebUI.click(findTestObject('Customer Analytics/button_SortBy'))

WebUI.waitForElementVisible(findTestObject('Customer Analytics/option_SortBy', [('sortOption') : 'Cost']), 5)

WebUI.click(findTestObject('Customer Analytics/option_SortBy', [('sortOption') : 'Cost']))

WebUI.delay(1)

WebUI.click(findTestObject('Customer Analytics/button_ToggleSortOrder'))

WebUI.delay(1)

WebUI.verifyElementVisible(findTestObject('Customer Analytics/table_CustomerList'))

WebUI.closeBrowser()

