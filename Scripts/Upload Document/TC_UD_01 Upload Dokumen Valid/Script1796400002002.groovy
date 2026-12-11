import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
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

WebUI.click(findTestObject('Common/nav_UploadDocuments'))

WebUI.waitForElementVisible(findTestObject('Upload Document/button_AddDocument'), 10)

WebUI.click(findTestObject('Upload Document/button_AddDocument'))

WebUI.waitForElementVisible(findTestObject('Upload Document/modal_UploadDialog'), 10)

WebUI.verifyElementVisible(findTestObject('Upload Document/combobox_DocumentType'))

WebUI.uploadFile(findTestObject('Upload Document/input_FileUpload'), RunConfiguration.getProjectDir() + '/Data Files/outstanding_report.pdf')

WebUI.waitForElementClickable(findTestObject('Upload Document/button_UploadSubmit'), 10)

WebUI.click(findTestObject('Upload Document/button_UploadSubmit'))

WebUI.delay(2)

WebUI.verifyElementVisible(findTestObject('Upload Document/table_DocumentList'))

WebUI.closeBrowser()

