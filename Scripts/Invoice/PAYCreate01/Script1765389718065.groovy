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
import com.kms.katalon.core.webui.common.WebUiCommonHelper as WebUiCommonHelper
import java.util.Arrays as Arrays

WebUI.openBrowser('')

WebUI.navigateToUrl('http://localhost:5173/')

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/div_Dashboard_ListMenu py-3 px-4 flex items_5f7129'))

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/button_Invoice_addProductButton'))

WebUI.setText(findTestObject('Object Repository/Page_Electronics Shop/input_Customer phone_customerPhoneInput'), '0123456789')

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/button_Customer phone_MuiButtonBase-root Mu_553878'))

WebUI.setText(findTestObject('Object Repository/Page_Electronics Shop/input_Type Variant SKU_searchProductVariantInput'), 
    'VAR01')

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/button_Type Variant SKU_MuiButtonBase-root _fc6841'))

WebUI.setText(findTestObject('Object Repository/Page_Electronics Shop/input_Quantity_quatanty'), '1')

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/button_Quantity_MuiButtonBase-root MuiButto_02031a'))

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/button_Cancel_addProductButton'))

WebUI.delay(3)