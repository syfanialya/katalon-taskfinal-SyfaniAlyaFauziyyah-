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

Mobile.tap(findTestObject('Homepage/Btn - Add Task'), 0)

Mobile.verifyElementVisible(findTestObject('Object Repository/Task Page/TextView - Add Task'), 0)

Mobile.verifyElementVisible(findTestObject('Object Repository/Task Page/TextView - Task Title'), 0)

Mobile.setText(findTestObject('Object Repository/Task Page/Input Text - Enter task title'), title_task, 0)

Mobile.verifyElementVisible(findTestObject('Object Repository/Task Page/TextView - What is to be done'), 0)

Mobile.setText(findTestObject('Object Repository/Task Page/Input Text - Enter your task'), criteria_completed, 0)

Mobile.verifyElementVisible(findTestObject('Object Repository/Task Page/TextView - Set reminder date and time (optional)'), 
    0)

Mobile.tap(findTestObject('Object Repository/Task Page/Input - Set Date'), 0)

Mobile.tap(findTestObject('Object Repository/Task Page/Set Date/Year - 2025'), 0)

Mobile.tap(findTestObject('Object Repository/Task Page/Set Date/TextView - 2025'), 0)

Mobile.tap(findTestObject('Object Repository/Task Page/Set Date/Date - 4'), 0)

Mobile.tap(findTestObject('Object Repository/Task Page/Set Date/Btn - OK Set date'), 0)

Mobile.tap(findTestObject('Object Repository/Task Page/Input - Set Time'), 0)

Mobile.tap(findTestObject('Object Repository/Task Page/Set Time/Hour - 1'), 0)

Mobile.tap(findTestObject('Object Repository/Task Page/Set Time/Minute - 00'), 0)

Mobile.tap(findTestObject('Object Repository/Task Page/Set Time/RadioButton - PM'), 0)

Mobile.tap(findTestObject('Object Repository/Task Page/Set Time/Btn - OK Set time'), 0)

Mobile.verifyElementVisible(findTestObject('Object Repository/Task Page/TextView - Add to category'), 0)

Mobile.tap(findTestObject('Object Repository/Task Page/Category/Category Option'), 0)

String Category = category

switch (Category) {
    case 'Banking':
        Mobile.tap(findTestObject('Object Repository/Task Page/Category/CheckedTextView - Banking'), 0)

        break
    case 'Business':
        Mobile.tap(findTestObject('Object Repository/Task Page/Category/CheckedTextView - Business'), 0)

        break
    case 'Insurance':
        Mobile.tap(findTestObject('Object Repository/Task Page/Category/CheckedTextView - Insurance'), 0)

        break
    case 'Personal':
        Mobile.tap(findTestObject('Object Repository/Task Page/Category/CheckedTextView - Personal'), 0)

        break
    case 'Shopping':
        Mobile.tap(findTestObject('Object Repository/Task Page/Category/CheckedTextView - Shopping'), 0)

        break
}

Mobile.verifyElementVisible(findTestObject('Object Repository/Task Page/Save Task'), 0)

Mobile.tap(findTestObject('Object Repository/Task Page/Save Task'), 0)

Mobile.verifyElementText(findTestObject('Homepage/Task/TextView - title_task'), title_task)

Mobile.verifyElementText(findTestObject('Object Repository/Homepage/Task/TextView - criteria_completed'), criteria_completed)

Mobile.verifyElementText(findTestObject('Object Repository/Homepage/Task/TextView - category'), category)

