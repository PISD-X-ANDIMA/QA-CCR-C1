import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

String email = 'stevanusimanuel@andima.co.id'
String password = '@CCR12345a'
String searchOverdue = 'CEVA'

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

WebUI.waitForElementVisible(findTestObject('Overdue Alert/input_SearchOverdue'), 10)

WebUI.setText(findTestObject('Overdue Alert/input_SearchOverdue'), searchOverdue)

WebUI.delay(1)

WebUI.verifyElementVisible(findTestObject('Overdue Alert/table_OverdueList'))

WebUI.clearText(findTestObject('Overdue Alert/input_SearchOverdue'))

WebUI.delay(1)

WebUI.click(findTestObject('Overdue Alert/button_AgingBucketFilter'))

WebUI.waitForElementVisible(findTestObject('Overdue Alert/option_DropdownFilter', [('optionText') : '> 60 Days']), 5)

WebUI.click(findTestObject('Overdue Alert/option_DropdownFilter', [('optionText') : '> 60 Days']))

WebUI.delay(1)

WebUI.click(findTestObject('Overdue Alert/button_RiskStatusFilter'))

WebUI.waitForElementVisible(findTestObject('Overdue Alert/option_DropdownFilter', [('optionText') : 'High Risk']), 5)

WebUI.click(findTestObject('Overdue Alert/option_DropdownFilter', [('optionText') : 'High Risk']))

WebUI.delay(1)

WebUI.verifyElementVisible(findTestObject('Overdue Alert/table_OverdueList'))

WebUI.closeBrowser()

