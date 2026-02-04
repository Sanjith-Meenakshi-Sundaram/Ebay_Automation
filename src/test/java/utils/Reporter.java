//package utils;
//
//import java.io.File;
//import java.io.IOException;
//import java.text.SimpleDateFormat;
//import java.util.Date;
//
//import org.apache.commons.io.FileUtils;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.WebDriver;
//
//import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.MediaEntityBuilder;
//import com.aventstack.extentreports.Status;
//
//public class Reporter {
//
//    public static void generateReport(WebDriver driver, ExtentTest extTest, Status status, String stepMessage) {
//
//        if (status.equals(Status.PASS)) {
//
//            System.out.println(" ******* " + stepMessage + " is passed");
//            if (extTest != null) {
//                extTest.log(status, stepMessage);
//            }
//
//
//        } else if (status.equals(Status.FAIL)) {
//
//            System.out.println("***************** " + stepMessage + " is failed");
//
//            try {
//                // Take screenshot as Base64
//                String base64 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
//
//                // Log message + screenshot in Extent Report
//                extTest.log(status, stepMessage,
//                        MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
//
//            } catch (Exception e) {
//                System.out.println("Screenshot capture failed: " + e.getMessage());
//            }
//        }
//    }
//
//
//    // Save screenshot as file (not used now)
//    public static String captureScreenshot(WebDriver driver, String errorMessage) {
//
//        String userDir = System.getProperty("user.dir");
//
//        Date date = new Date();
//        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy_HH_mm_ss");
//        String dateTime = sdf.format(date);
//
//        String fileName = userDir + "\\screenshots\\" + errorMessage + "_" + dateTime + ".png";
//
//        TakesScreenshot scrShot = (TakesScreenshot) driver;
//        File srcFile = scrShot.getScreenshotAs(OutputType.FILE);
//        File destFile = new File(fileName);
//
//        try {
//            FileUtils.copyFile(srcFile, destFile);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//
//        return fileName;
//    }
//}
