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

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/div_Staff_ListMenu py-3 px-4 flex items-cen_b65438'))

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/svg_description for promotion 1_MuiSvgIcon-_edcf7b'))

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/button_End promotion_cancelAddPromotionButton'))

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/button_test_MuiButtonBase-root MuiIconButto_38c026'))

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/path'))

WebUI.setText(findTestObject('Object Repository/Page_Electronics Shop/input_Name_name'), 'test update')

WebUI.doubleClick(findTestObject('Object Repository/Page_Electronics Shop/input_Name_name'))

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/input_Name_name'))

WebUI.setText(findTestObject('Object Repository/Page_Electronics Shop/input_Description_description'), 'test update')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Electronics Shop/select_Finish Date_selectedProduct'), 
    '8', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Electronics Shop/select_Finish Date_selectedVariant'), 
    '5', true)

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/button_Finish Date_addRowButton'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Electronics Shop/select_Finish Date_selectedVariant'), 
    '6', true)

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/button_Finish Date_addRowButton'))

WebUI.setText(findTestObject('Object Repository/Page_Electronics Shop/input_VAR01 - Xanh - Ln_w-16 text-center'), '0')

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/div__css-1tdeh38'))

WebUI.click(findTestObject('Object Repository/Page_Electronics Shop/button_Cancel_confirmUpdatePromotionButton'))

WebUI.delay(3)