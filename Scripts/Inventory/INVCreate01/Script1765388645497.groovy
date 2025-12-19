import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.navigateToUrl('http://localhost:5173/')

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/div_Invoice_ListMenu py-3 px-4 flex items-c_53779b'))

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/button_Inventory_openImportPopupButton'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Electronics Shop/select_Choose provider_selectedProduct'), 
    '8', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Electronics Shop/select_Choose provider_selectedVariant'), 
    '6', true)

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/button_Choose provider_addRowButton'))

WebUI.setText(findTestObject('Object Repository/Page_Electronics Shop/input_Shipping cost_shippingCostInput'), '1000')

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/button_Cancel_confirmImportButton'))

WebUI.delay(3)