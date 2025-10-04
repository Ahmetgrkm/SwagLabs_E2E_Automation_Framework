package hooks;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter; // <-- 5.x için güncellendi
import com.aventstack.extentreports.reporter.configuration.Theme;
import io.cucumber.java.*;
import utils.DriverFactory;
import utils.ConfigReader;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    private static ExtentReports extent;
    private static ThreadLocal<com.aventstack.extentreports.ExtentTest> tlTest = new ThreadLocal<>();

    // Tüm senaryolardan önce çalışır
    @BeforeAll
    public static void beforeAll() {
        // ExtentSparkReporter oluşturuldu ve rapor dosyası yolu belirtildi
        ExtentSparkReporter spark = new ExtentSparkReporter("target/extent-report.html");
        spark.config().setTheme(Theme.STANDARD); // tema ayarı
        spark.config().setReportName("Automation Test Report"); // opsiyonel rapor adı
        spark.config().setDocumentTitle("SwagLabs Test Report"); // opsiyonel başlık

        extent = new ExtentReports();
        extent.attachReporter(spark); // Spark reporter attach edildi
    }

    // Her senaryodan önce çalışır
    @Before
    public void beforeScenario(Scenario scenario) {
        com.aventstack.extentreports.ExtentTest test = extent.createTest(scenario.getName());
        tlTest.set(test); // Thread-safe test objesi
    }

    // Her senaryodan sonra çalışır
    @After
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            // Screenshot al ve Base64 olarak rapora ekle
            byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
            tlTest.get().addScreenCaptureFromBase64String(java.util.Base64.getEncoder().encodeToString(screenshot));
            tlTest.get().fail("Scenario failed");
        } else {
            tlTest.get().pass("Scenario passed");
        }
        DriverFactory.quitDriver(); // driver kapat
    }

    // Tüm senaryolardan sonra çalışır
    @AfterAll
    public static void afterAll() {
        if (extent != null) {
            extent.flush(); // raporu diske yaz
        }
    }
}
