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

WebUI.waitForElementVisible(findTestObject('Sales Overview/button_SeriesFilter'), 10)

WebUI.click(findTestObject('Sales Overview/button_SeriesFilter'))

WebUI.waitForElementVisible(findTestObject('Sales Overview/option_SeriesFilter', [('series') : 'Revenue']), 5)

WebUI.click(findTestObject('Sales Overview/option_SeriesFilter', [('series') : 'Revenue']))

WebUI.delay(1)

WebUI.click(findTestObject('Sales Overview/button_SeriesFilter'))

WebUI.waitForElementVisible(findTestObject('Sales Overview/option_SeriesFilter', [('series') : 'Cost']), 5)

WebUI.click(findTestObject('Sales Overview/option_SeriesFilter', [('series') : 'Cost']))

WebUI.delay(1)

WebUI.click(findTestObject('Sales Overview/button_SeriesFilter'))

WebUI.waitForElementVisible(findTestObject('Sales Overview/option_SeriesFilter', [('series') : 'Outstanding']), 5)

WebUI.click(findTestObject('Sales Overview/option_SeriesFilter', [('series') : 'Outstanding']))

WebUI.delay(1)

WebUI.click(findTestObject('Sales Overview/button_SeriesFilter'))

WebUI.waitForElementVisible(findTestObject('Sales Overview/option_SeriesFilter', [('series') : 'All']), 5)

WebUI.click(findTestObject('Sales Overview/option_SeriesFilter', [('series') : 'All']))

WebUI.delay(1)

WebUI.verifyElementVisible(findTestObject('Sales Overview/card_SalesCostTrend'))

WebUI.closeBrowser()

