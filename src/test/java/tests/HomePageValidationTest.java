package tests;

import core.ConfigReader;
import core.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.Properties;

public class HomePageValidationTest {

    private WebDriver driver;
    private Properties config;

    @Parameters({"browser"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("chrome") String browser) {
        // Day-30: load environment (default: staging) dari -Penv → -Denv
        String env = System.getProperty("env", "staging");
        config = ConfigReader.loadProperties(env);

        // Init driver
        DriverManager.initDriver(browser);
        driver = DriverManager.getDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        // Buka URL dari properties (prefer app.url, fallback test.url)
        String url = config.getProperty("app.url",
                config.getProperty("test.url", "https://www.saucedemo.com/"));
        driver.get(url);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }

    // === TUGAS A: Hard Assert (sengaja dibuat salah agar FAIL & trigger screenshot) ===
    @Test(description = "Hard Assert: cek title pada homepage (expect salah untuk memicu screenshot)")
    public void hardAssertHomeTitle() {
        String actualTitle = driver.getTitle();   // title nyata dari halaman
        String expectedTitle = "Bimbingan";       // SENGAJA salah → FAIL
        Assert.assertEquals(actualTitle, expectedTitle, "Title homepage harus sesuai");
    }

    // === TUGAS B: Soft Assert (kumpulkan semua hasil, fail di akhir) ===
    @Test(description = "Soft Assert: beberapa validasi UI; minimal satu dibuat gagal")
    public void softAssertHomepageLMS() {
        SoftAssert softly = new SoftAssert();

        boolean logoVisible = true; // placeholder PASS
        softly.assertTrue(logoVisible, "Logo harus terlihat");

        // SENGAJA salah supaya ada 1 gagal
        softly.assertEquals(driver.getTitle(), "Dibimbing", "Title harus 'Dibimbing'");

        int sidebarMenuCount = 6; // placeholder PASS
        softly.assertTrue(sidebarMenuCount >= 6, "Sidebar minimal 6 menu");

        // Lapor semua hasil di akhir (jika ada yang gagal, FAIL terjadi di sini)
        softly.assertAll();
    }
}
