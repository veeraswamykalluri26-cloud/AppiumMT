package base;

import utils.DeviceManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.testng.annotations.*;

import java.time.Duration;

public class Hooks {

    protected static AppiumDriverLocalService service;
    protected AndroidDriver driver;

    @BeforeSuite
    public void startServer() {
        service = new AppiumServiceBuilder()
                .usingAnyFreePort()
                .build();
        service.start();
        System.out.println("Appium Server Started here");
    }

    @BeforeMethod
    public void setUp() {

        UiAutomator2Options options = new UiAutomator2Options();
        //add desired capabilities here
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");

        String deviceId = DeviceManager.getConnectedDevice();
        options.setUdid(deviceId);

        options.setAppPackage("com.google.android.youtube");
        options.setAppActivity("com.google.android.youtube.app.honeycomb.Shell$HomeActivity");

        driver = new AndroidDriver(service.getUrl(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        System.out.println("Driver Session created Succesfully");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Driver Quits here");
        }
    }

    @AfterSuite
    public void stopServer() {
        if (service != null) {
            service.stop();
            System.out.println("Appium Server Stops here");
        }
    }
}
