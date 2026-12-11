import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

String email = 'stevanusimanuel@andima.co.id'
String password = '@CCR12345a'

WebUI.openBrowser('')

WebUI.navigateToUrl('https://andima-ccr.vercel.app/')

WebUI.waitForElementVisible(findTestObject('Common/input_email'), 15)

WebUI.setText(findTestObject('Common/input_email'), email)

WebUI.setText(findTestObject('Common/input_password'), password)

WebUI.click(findTestObject('Common/button_LOGIN'))

WebUI.waitForElementVisible(findTestObject('Common/card_FinanceModule'), 15)

WebUI.click(findTestObject('Common/card_FinanceModule'))

WebUI.waitForElementVisible(findTestObject('Common/nav_SalesOverview'), 15)

WebUI.click(findTestObject('Common/nav_SalesOverview'))

WebUI.waitForElementVisible(findTestObject('Sales Overview/h1_SalesOverview'), 10)

WebUI.verifyElementVisible(findTestObject('Sales Overview/heading_SalesCostTrend'))

WebUI.verifyElementVisible(findTestObject('Sales Overview/card_SalesCostTrend'))

WebUI.verifyElementVisible(findTestObject('Sales Overview/button_SeriesFilter'))

WebUI.verifyElementVisible(findTestObject('Sales Overview/button_ExportSalesOverview'))

WebUI.verifyElementVisible(findTestObject('Sales Overview/region_MacroAnalytics'))

WebUI.verifyElementPresent(findTestObject('Sales Overview/svg_ChartContainer'), 10)

WebUI.closeBrowser()

