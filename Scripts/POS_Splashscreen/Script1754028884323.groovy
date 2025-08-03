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

WebUI.callTestCase(findTestCase('Block/Open App'), [:], FailureHandling.STOP_ON_FAILURE)

//Mobile.verifyElementVisible(findTestObject('Object Repository/PopUp Page/Pop Up Version/Pop Up Allert'), 0)

Mobile.verifyElementText(findTestObject('Object Repository/PopUp Page/Pop Up Version/TextView - Todo Pop Up'), 'Todo')

Mobile.verifyElementText(findTestObject('Object Repository/PopUp Page/Pop Up Version/TextView - Pop Up Allert Version'), 
    'This app was built for an older version of Android. It might not work properly and doesn\'t include the latest security and privacy protections. Check for an update, or contact the app\'s developer.')

Mobile.tap(findTestObject('Object Repository/PopUp Page/Pop Up Version/Btn - OK'), 0)

Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 1 Page/ImageView Splashscreen 1'), 0)

Mobile.verifyElementText(findTestObject('Object Repository/Splashscreen 1 Page/TextView - Create task and Modify, Add reminder and Specify category of Task'), 
    'Create task and Modify, \nAdd reminder and Specify \ncategory of Task.')

Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 1 Page/Indicator Page - Splashscreen 1'), 0)

String Action = userAction

switch (Action) {
    case 'Skip Splashscreen 1':
        Mobile.tap(findTestObject('Splashscreen 1 Page/Btn TextView - Skip Splashscreen 1'), 0)

        Mobile.verifyElementVisible(findTestObject('Homepage/TextView - Todo Homepage'), 0)

        Mobile.verifyElementVisible(findTestObject('Homepage/Btn - Menu'), 0)

        Mobile.verifyElementText(findTestObject('Homepage/TextView - No task to show'), 'No task to show')

        Mobile.verifyElementVisible(findTestObject('Object Repository/Homepage/Btn Plus Add Task'), 0)

        break
    case 'Skip Splashscreen 2':
        Mobile.swipe(800, 1000, 100, 1000)

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 2 Page/ImageView Splashscreen 2'), 0)

        Mobile.verifyElementText(findTestObject('Object Repository/Splashscreen 2 Page/TextView - Create Category, Modify and Manage'), 
            'Create Category, Modify and Manage')

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 2 Page/Indicator Page - Splashscreen 2'), 
            0)

        Mobile.tap(findTestObject('Splashscreen 2 Page/Btn TextView - Skip Splashscreen 2'), 0)

        Mobile.verifyElementVisible(findTestObject('Homepage/TextView - Todo Homepage'), 0)

        Mobile.verifyElementVisible(findTestObject('Homepage/Btn - Menu'), 0)

        Mobile.verifyElementText(findTestObject('Homepage/TextView - No task to show'), 'No task to show')

        Mobile.verifyElementVisible(findTestObject('Object Repository/Homepage/Btn Plus Add Task'), 0)

        break
    case 'Skip Splashscreen 3':
        Mobile.swipe(800, 1000, 100, 1000)

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 2 Page/ImageView Splashscreen 2'), 0)

        Mobile.verifyElementText(findTestObject('Object Repository/Splashscreen 2 Page/TextView - Create Category, Modify and Manage'), 
            'Create Category, Modify and Manage')

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 2 Page/Indicator Page - Splashscreen 2'), 
            0)

        Mobile.swipe(800, 1000, 100, 1000)

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 3 Page/ImageView Splashscreen 3-1'), 
            0)

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 3 Page/ImageView Splashscreen 3-2'), 
            0)

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 3 Page/ImageView Splashscreen 3-3'), 
            0)

        Mobile.verifyElementText(findTestObject('Object Repository/Splashscreen 3 Page/TextView - Tap on task for more details.Swipe right to finish task and Swipe Right to delete task'), 
            'Tap on task for more details.\nSwipe right to finish task and Swipe Right to delete task.')

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 3 Page/Indicator Page - Splashscreen 3'), 
            0)

        Mobile.tap(findTestObject('Splashscreen 3 Page/Btn TextView - Skip Splashscreen 3'), 0)
    case 'No Skip':
        Mobile.swipe(800, 1000, 100, 1000)

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 2 Page/ImageView Splashscreen 2'), 0)

        Mobile.verifyElementText(findTestObject('Object Repository/Splashscreen 2 Page/TextView - Create Category, Modify and Manage'), 
            'Create Category, Modify and Manage')

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 2 Page/Indicator Page - Splashscreen 2'), 
            0)

        Mobile.swipe(800, 1000, 100, 1000)

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 3 Page/ImageView Splashscreen 3-1'), 
            0)

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 3 Page/ImageView Splashscreen 3-2'), 
            0)

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 3 Page/ImageView Splashscreen 3-3'), 
            0)

        Mobile.verifyElementText(findTestObject('Object Repository/Splashscreen 3 Page/TextView - Tap on task for more details.Swipe right to finish task and Swipe Right to delete task'), 
            'Tap on task for more details.\nSwipe right to finish task and Swipe Right to delete task.')

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 3 Page/Indicator Page - Splashscreen 3'), 
            0)

        Mobile.swipe(800, 1000, 100, 1000)

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 4 Page/Icon TODO - Splashscreen 4'), 
            0)

        Mobile.tap(findTestObject('Object Repository/Splashscreen 4 Page/Btn - GET STARTED'), 0)

        Mobile.verifyElementVisible(findTestObject('Object Repository/Homepage/TextView - Todo Homepage'), 0)

        Mobile.verifyElementVisible(findTestObject('Object Repository/Homepage/Btn Menu'), 0)

        Mobile.verifyElementText(findTestObject('Homepage/TextView - No task to show'), 'No task to show')

        Mobile.verifyElementVisible(findTestObject('Object Repository/Homepage/Btn Plus Add Task'), 0)

        break
    default:
        Mobile.swipe(800, 1000, 100, 1000)

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 2 Page/ImageView Splashscreen 2'), 0)

        Mobile.verifyElementText(findTestObject('Object Repository/Splashscreen 2 Page/TextView - Create Category, Modify and Manage'), 
            'Create Category, Modify and Manage')

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 2 Page/Indicator Page - Splashscreen 2'), 
            0)

        Mobile.swipe(800, 1000, 100, 1000)

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 3 Page/ImageView Splashscreen 3-1'), 
            0)

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 3 Page/ImageView Splashscreen 3-2'), 
            0)

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 3 Page/ImageView Splashscreen 3-3'), 
            0)

        Mobile.verifyElementText(findTestObject('Object Repository/Splashscreen 3 Page/TextView - Tap on task for more details.Swipe right to finish task and Swipe Right to delete task'), 
            'Tap on task for more details.\nSwipe right to finish task and Swipe Right to delete task.')

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 3 Page/Indicator Page - Splashscreen 3'), 
            0)

        Mobile.swipe(800, 1000, 100, 1000)

        Mobile.verifyElementVisible(findTestObject('Object Repository/Splashscreen 4 Page/Icon TODO - Splashscreen 4'), 
            0)

        Mobile.tap(findTestObject('Object Repository/Splashscreen 4 Page/Btn - GET STARTED'), 0)

        break
}

Mobile.verifyElementVisible(findTestObject('Object Repository/Homepage/TextView - Todo Homepage'), 0)

Mobile.verifyElementVisible(findTestObject('Object Repository/Homepage/Btn Menu'), 0)

Mobile.verifyElementText(findTestObject('Homepage/TextView - No task to show'), 'No task to show')

Mobile.verifyElementVisible(findTestObject('Object Repository/Homepage/Btn Plus Add Task'), 0)

