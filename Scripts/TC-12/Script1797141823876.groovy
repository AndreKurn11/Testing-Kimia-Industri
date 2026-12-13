import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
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

WebUI.openBrowser(null)

WebUI.navigateToUrl('https://kimiaindustri.fst.unja.ac.id/')

WebUI.click(findTestObject('Page_Program Studi Kimia Industri  Inovasi Kimia untuk Industri Hijau/i_fa fa-angle-down dropdown-icon'))

WebUI.mouseOver(findTestObject('Page_Program Studi Kimia Industri  Inovasi Kimia untuk Industri Hijau/li_menu-item-2923'))

WebUI.click(findTestObject('Page_Program Studi Kimia Industri  Inovasi Kimia untuk Industri Hijau/div_Penelitian  Publikasi'))

WebUI.click(findTestObject('Page_Penelitian  Publikasi  Program Studi Kimia Industri/a_Home'))

WebUI.click(findTestObject('Page_Program Studi Kimia Industri  Inovasi Kimia untuk Industri Hijau/a_Scientech Expo Jadi Wadah Program Studi Kimia'))

WebUI.click(findTestObject('Page_Scientech Expo Jadi Wadah Program Studi Kimia Industri Perkenalkan Produk Unggulan  Program Studi Kimia Industri/a_Berita Kampus'))

