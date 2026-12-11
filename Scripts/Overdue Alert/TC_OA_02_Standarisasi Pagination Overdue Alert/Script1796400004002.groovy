import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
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

WebUI.click(findTestObject('Common/nav_OverdueAlert'))

WebUI.waitForElementVisible(findTestObject('Common/pagination_RowsPerPageDropdown'), 10)

WebUI.click(findTestObject('Common/pagination_RowsPerPageDropdown'))

WebUI.waitForElementVisible(findTestObject('Common/pagination_OptionSize', [('pageSize') : '20']), 5)

WebUI.click(findTestObject('Common/pagination_OptionSize', [('pageSize') : '20']))

WebUI.delay(1)

WebUI.verifyElementVisible(findTestObject('Overdue Alert/table_OverdueList'))

WebUI.click(findTestObject('Common/pagination_NextPage'), FailureHandling.OPTIONAL)

WebUI.delay(1)

WebUI.click(findTestObject('Common/pagination_PageNumber', [('pageNumber') : '2']), FailureHandling.OPTIONAL)

WebUI.delay(1)

WebUI.click(findTestObject('Common/pagination_PrevPage'), FailureHandling.OPTIONAL)

WebUI.delay(1)

WebUI.verifyElementVisible(findTestObject('Overdue Alert/table_OverdueList'))

WebUI.closeBrowser()

