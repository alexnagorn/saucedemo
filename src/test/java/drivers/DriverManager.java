package drivers; // пакет для управления браузером


import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver; // интерфейс драйвера из Selenium
import org.openqa.selenium.chrome.ChromeDriver; // реализация драйвера для Chrome
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverManager { // менеджер: создать / отдать / закрыть браузер

    private static WebDriver driver; // пустая переменная, хранит текущий экземпляр браузера (сначала null)

    public static void createDriver() { // создать и сохранить браузер
        String browser = System.getProperty("browser", "chrome").toLowerCase();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        if ("firefox".equals(browser)) {
            WebDriverManager.firefoxdriver().setup();
            FirefoxOptions options = new FirefoxOptions();
            if (headless) {
                options.addArguments("--headless");
            }
            driver = new FirefoxDriver(options);
        } else if ("edge".equals(browser)) {
            WebDriverManager.edgedriver().setup();
            EdgeOptions options = new EdgeOptions();
            if (headless) {
                options.addArguments("--headless");
            }
            driver = new EdgeDriver(options);
        } else if ("chrome".equals(browser)) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            if (headless) {
                options.addArguments("--headless=new");
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-dev-shm-usage");
            }
            driver = new ChromeDriver(options);
        } else {
            throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
        if (!headless) {
            driver.manage().window().maximize(); // развернуть окно на весь экран
        }
    }
    public static WebDriver getDriver() { // отдать браузер pages/services/hooks
        return driver; // возвращаем тот же объект, что создали выше
    }
    public static void closeDriver() { // закрыть браузер и очистить ссылку
        if (driver != null) { // закрываем только если браузер ещё создан
            driver.quit(); // полностью закрыть Chrome и процесс драйвера
            driver = null; // обнулить поле, чтобы не держать мёртвую ссылку
        }
    }
}
