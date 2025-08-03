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

Mobile.verifyElementText(findTestObject('Homepage/Task/TextView - title_task'), title_task)

Mobile.verifyElementText(findTestObject('Homepage/Task/TextView - criteria_completed'), criteria_completed)

Mobile.verifyElementText(findTestObject('Homepage/Task/TextView - category'), category)

Mobile.verifyElementVisible(findTestObject('Homepage/Btn More action'), 0)

Mobile.tap(findTestObject('Homepage/Btn More action'), 0)

Mobile.tap(findTestObject('Homepage/Task/Action - Delete'), 0)

Mobile.verifyElementText(findTestObject('Object Repository/Delete Task/TextView - Delete Task'), 'Delete Task!')

Mobile.verifyElementText(findTestObject('Object Repository/Delete Task/TextView - Do you want to delete this task'), 'Do you want to delete this task?')

Mobile.tap(findTestObject('Object Repository/Delete Task/Btn - DELETE'), 0)

Mobile.delay(5, FailureHandling.STOP_ON_FAILURE)

Mobile.closeApplication()

