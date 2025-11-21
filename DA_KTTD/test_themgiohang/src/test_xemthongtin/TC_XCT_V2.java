package test_xemthongtin;

import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
public class TC_XCT_V2 {
	WebDriver driver;


    @BeforeClass
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
    
    @Test
    public void TC_XGH_01() throws InterruptedException {
    	driver.get("https://tiki.vn/");
        Thread.sleep(30000);
        System.out.println("-o0o- Kiểm thử chức năng TC_XCT_01 -o0o-");
        closeAdPopup(driver);

        driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div/div[2]/div[3]/div[2]/div/span/div[1]")).click();
        Thread.sleep(3000);
        layThongTinSanPham(driver);
    }
    
    @Test
    public void TC_XGH_02() throws InterruptedException {
    	driver.navigate().to("https://tiki.vn/");
        Thread.sleep(10000);
        System.out.println("-o0o- Kiểm thử chức năng TC_XCT_02 -o0o-");
        closeAdPopup(driver);
        driver.findElement(By.xpath("/html/body/div[1]/div[2]/header/div/div/div[2]/div[1]/div[1]/div/div/input")).sendKeys("Áo bóng đá");
        Thread.sleep(4000);
        driver.findElement(By.xpath("/html/body/div[1]/div[2]/header/div/div/div[2]/div[1]/div[1]/div/div/button")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div[2]/div[1]/div[2]/div[1]/div[1]/div/div/a")).click();
        Thread.sleep(2000);
        layThongTinSanPham(driver);
    }
    
    @Test
    public void TC_XGH_03() throws InterruptedException {
    	driver.navigate().to("https://tiki.vn/");
        Thread.sleep(10000);
        System.out.println("-o0o- Kiểm thử chức năng TC_XCT_03 -o0o-");
      
        driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div/div[1]/div[1]/div[11]/div/a/div[2]")).click();
        Thread.sleep(2000);
        
        driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div/div[2]/div[2]/div[3]/div[2]/a[1]/div/div[1]/img")).click();
        Thread.sleep(2000);
        
        driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div/div[2]/div[2]/div[5]/div/div[1]/div/div/div/a/span/div[1]/div[3]/picture/img")).click();
        Thread.sleep(2000);
        layThongTinSanPham(driver);
    }
    
    
    
    // Hàm lấy thông tin sản phẩm (gọi các hàm con)
    public static void layThongTinSanPham(WebDriver driver) {
        try {
            // Tìm tên sản phẩm
            WebElement tenSanPham = driver.findElement(By.xpath("//h1[contains(@class, 'sc-c0f8c612-0')]"));

            // Tìm giá sản phẩm
            WebElement giaSanPham = driver.findElement(By.xpath("//div[contains(@class, 'product-price__current-price')]"));

            // In thông tin tên và giá sản phẩm
            System.out.println("Tên sản phẩm: " + tenSanPham.getText());
            System.out.println("Giá sản phẩm: " + giaSanPham.getText());

            
            layThongTinChiTiet(driver);

        } catch (Exception e) {
            System.out.println("Lỗi khi lấy thông tin sản phẩm: " + e.getMessage());
        }
    }

    // Hàm lấy thông tin chi tiết sản phẩm
    public static void layThongTinChiTiet(WebDriver driver) {
        try {
            // Lấy danh sách thông tin chi tiết
            List<WebElement> thongTinChiTiet = driver.findElements(By.xpath("//div[contains(@class, 'sc-34e0efdc-1')]"));

            System.out.println("Thông tin chi tiết:");
            for (WebElement item : thongTinChiTiet) {
                System.out.println("- " + item.getText());
            }

        } catch (Exception e) {
            System.out.println("Không tìm thấy thông tin chi tiết: " + e.getMessage());
        }
    }
    public void closeAdPopup(WebDriver driver) throws InterruptedException {
        try {
            WebElement closePopup = driver.findElement(By.xpath("//img[@alt='close-icon']"));
            closePopup.click();
            Thread.sleep(2000); // Đợi để chắc chắn popup đã đóng
        } catch (NoSuchElementException e) {
            System.out.println("Không có popup quảng cáo");
        }
    }
}

