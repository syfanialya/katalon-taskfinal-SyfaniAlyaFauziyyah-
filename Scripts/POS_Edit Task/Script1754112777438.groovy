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

Mobile.tap(findTestObject('Homepage/Task/Action - Edit'), 0)

Mobile.verifyElementVisible(findTestObject('Task Page/TextView - Add Task'), 0)

Mobile.verifyElementVisible(findTestObject('Task Page/TextView - Task Title'), 0)

Mobile.getText(findTestObject('Object Repository/Edit Task/Edit - title_task'), 0)

Mobile.setText(findTestObject('Object Repository/Edit Task/Edit - title_task'), edit_title_task, 0)

Mobile.verifyElementVisible(findTestObject('Object Repository/Task Page/TextView - What is to be done'), 0)

Mobile.getText(findTestObject('Object Repository/Edit Task/Edit - criteria_completed'), 0)

Mobile.setText(findTestObject('Object Repository/Edit Task/Edit - criteria_completed'), edit_criteria_completed, 0)

Mobile.verifyElementVisible(findTestObject('Task Page/TextView - Set reminder date and time (optional)'), 0)

Mobile.getText(findTestObject('Object Repository/Edit Task/Set Date - Mon, 4 Aug 2025'), 0)

Mobile.getText(findTestObject('Object Repository/Edit Task/Set Time - 100 PM'), 0)

Mobile.tap(findTestObject('Object Repository/Task Page/Category/Category Option'), 0)

String Category = edit_category

switch (Category) {
    case 'Banking':
        Mobile.tap(findTestObject('Object Repository/Edit Task/Category/CheckedTextView - Banking'), 0)

        break
    case 'Business':
        Mobile.tap(findTestObject('Object Repository/Edit Task/Category/CheckedTextView - Business'), 0)

        break
    case 'Insurance':
        Mobile.tap(findTestObject('Object Repository/Edit Task/Category/CheckedTextView - Insurance'), 0)

        break
    case 'Personal':
        Mobile.tap(findTestObject('Object Repository/Edit Task/Category/CheckedTextView - Personal'), 0)

        break
    case 'Shopping':
        Mobile.tap(findTestObject('Object Repository/Edit Task/Category/CheckedTextView - Shopping'), 0)

        break
}

Mobile.tap(findTestObject('Task Page/Save Task'), 0)

Mobile.verifyElementText(findTestObject('Homepage/Task/TextView - title_task'), edit_title_task)

Mobile.verifyElementText(findTestObject('Homepage/Task/TextView - criteria_completed'), edit_criteria_completed)

Mobile.verifyElementText(findTestObject('Homepage/Task/TextView - category'), edit_category)

