package test_locdanhgiasp;

import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.*;

public class TC_LDG {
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
    public void TC_LDG_01() throws InterruptedException {
        driver.get("https://tiki.vn/");
        Thread.sleep(30000);
        try {
            WebElement closePopup = driver.findElement(By.xpath("//img[@alt='close-icon']"));
            closePopup.click();
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("Không có popup quảng cáo");
        }
        System.out.println("-o0o- Kiểm thử chức năng TC_LDG_01 -o0o-");
        WebElement inputTimKiem = driver.findElement(By.xpath("//input[@data-view-id='main_search_form_input']"));
        inputTimKiem.sendKeys("Hạt mix 8 loại hạt dinh dưỡng");
        Thread.sleep(2000);
        inputTimKiem.sendKeys(Keys.RETURN);
        Thread.sleep(3000);

        WebElement sanPham = driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[2]/div[1]/div[3]/div/div/div/a/span/div[2]/div[1]/div[2]/div[1]/h3"));
        sanPham.click();
        Thread.sleep(5000);

        Actions actions = new Actions(driver);
        for (int i = 0; i < 6; i++) {
            actions.sendKeys(Keys.PAGE_DOWN).perform();
            Thread.sleep(500);
        }
        Thread.sleep(1000);

        for (int soSao = 5; soSao >= 1; soSao--) {
            locDanhGia(soSao);
            
        }
    }
    
    @Test
    public void TC_LDG_02() throws InterruptedException {
        driver.get("https://tiki.vn/");
        Thread.sleep(10000);

        try {
            WebElement closePopup = driver.findElement(By.xpath("//img[@alt='close-icon']"));
            closePopup.click();
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("Không có popup quảng cáo");
        }

        System.out.println("-o0o- Kiểm thử chức năng TC_LDG_02 -o0o-");

        WebElement inputTimKiem = driver.findElement(By.xpath("//input[@data-view-id='main_search_form_input']"));
        inputTimKiem.sendKeys("Hạt mix 8 loại hạt dinh dưỡng");
        Thread.sleep(2000);
        inputTimKiem.sendKeys(Keys.RETURN);
        Thread.sleep(3000);

        WebElement sanPham = driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[2]/div[1]/div[3]/div/div/div/a/span/div[2]/div[1]/div[2]/div[1]/h3"));
        sanPham.click();
        Thread.sleep(5000);

        Actions actions = new Actions(driver);
        for (int i = 0; i < 6; i++) {
            actions.sendKeys(Keys.PAGE_DOWN).perform();
            Thread.sleep(500);
        }
        Thread.sleep(1000);
        
        WebElement btnHinhanh = driver.findElement(By.xpath("//*[@id=\"customer-review-widget-id\"]/div/div[2]/div/div[2]/div[2]/div[2]"));
        btnHinhanh.click();
        Thread.sleep(3000);
        // Kiểm tra có hình ảnh trong đánh giá không
        try {
            List<WebElement> danhGiaHinhAnh = driver.findElements(By.xpath("//div[contains(@class, 'review')]/descendant::img"));
            if (!danhGiaHinhAnh.isEmpty()) {
                System.out.println("✅ Có hình ảnh trong đánh giá.");
            } else {
                System.out.println("⚠️ Không có hình ảnh trong đánh giá.");
            }
        } catch (NoSuchElementException e) {
            System.out.println("⚠️ Không tìm thấy phần đánh giá.");
        }
    }

    @Test
    public void TC_LDG_03() throws InterruptedException {
        driver.get("https://tiki.vn/");
        Thread.sleep(10000);

        try {
            WebElement closePopup = driver.findElement(By.xpath("//img[@alt='close-icon']"));
            closePopup.click();
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("Không có popup quảng cáo");
        }
        System.out.println("-o0o- Kiểm thử chức năng TC_LDG_03 -o0o-");

        WebElement inputTimKiem = driver.findElement(By.xpath("//input[@data-view-id='main_search_form_input']"));
        inputTimKiem.sendKeys("Hạt mix 8 loại hạt dinh dưỡng");
        Thread.sleep(2000);
        inputTimKiem.sendKeys(Keys.RETURN);
        Thread.sleep(3000);
        
        WebElement sanPham = driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[2]/div[1]/div[3]/div/div/div/a/span/div[2]/div[1]/div[2]/div[1]/h3"));
        sanPham.click();
        Thread.sleep(5000);
        
        Actions actions = new Actions(driver);
	      for (int i = 0; i < 6; i++) {
	          actions.sendKeys(Keys.PAGE_DOWN).perform();
	          Thread.sleep(500);
	      }
	      Thread.sleep(1000);


     
	      WebElement btnDaMuaHang = driver.findElement(By.xpath("//*[@id=\"customer-review-widget-id\"]/div/div[2]/div/div[2]/div[2]/div[3]/span[2]"));
	      btnDaMuaHang.click();
	      Thread.sleep(3000);

	      // Lấy danh sách bình luận
	      List<WebElement> danhSachBinhLuan = driver.findElements(By.xpath("//div[contains(@class, 'review-comment')]"));

	      if (danhSachBinhLuan.isEmpty()) {
	          System.out.println("❌ Không tìm thấy bình luận nào.");
	      } else {
	          System.out.println("🔍 Kiểm tra nhãn 'Đã mua hàng' trong bình luận ...");
	          
	          try {
	              WebElement binhLuan = danhSachBinhLuan.get(0); 
	              WebElement daMuaHangLabel = binhLuan.findElement(By.xpath(".//*[contains(text(), 'Đã mua hàng')]"));
	              
	              if (daMuaHangLabel.isDisplayed()) {
	                  System.out.println("✅ Bình luận có nhãn 'Đã mua hàng'.");
	              }
	          } catch (NoSuchElementException e) {
	              System.out.println("⚠️ Bình luận không có nhãn 'Đã mua hàng'.");
	          }
	      }

    }
    
    @Test
    public void TC_LDG_04() throws InterruptedException {
        driver.get("https://tiki.vn/");
        Thread.sleep(10000);

        try {
            WebElement closePopup = driver.findElement(By.xpath("//img[@alt='close-icon']"));
            closePopup.click();
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("Không có popup quảng cáo");
        }
        System.out.println("-o0o- Kiểm thử chức năng TC_LDG_04 -o0o-");

        WebElement inputTimKiem = driver.findElement(By.xpath("//input[@data-view-id='main_search_form_input']"));
        inputTimKiem.sendKeys("Hạt mix 8 loại hạt dinh dưỡng");
        Thread.sleep(2000);
        inputTimKiem.sendKeys(Keys.RETURN);
        Thread.sleep(3000);
        
        WebElement sanPham = driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[2]/div[1]/div[3]/div/div/div/a/span/div[2]/div[1]/div[2]/div[1]/h3"));
        sanPham.click();
        Thread.sleep(5000);
        
        Actions actions = new Actions(driver);
	      for (int i = 0; i < 6; i++) {
	          actions.sendKeys(Keys.PAGE_DOWN).perform();
	          Thread.sleep(500);
	      }
	      Thread.sleep(1000);

	      WebElement btnmoinhat = driver.findElement(By.xpath("//*[@id=\"customer-review-widget-id\"]/div/div[2]/div/div[2]/div[2]/div[1]/span[2]"));
	      btnmoinhat.click();
	      Thread.sleep(3000);
	      
	      List<WebElement> danhGia = driver.findElements(By.xpath("//div[contains(@class, 'review-comment')]"));
	      
	      if (!danhGia.isEmpty()) {
	          System.out.println("Đánh giá mới nhất đã hiển thị: " + danhGia.get(0).getText());
	      } else {
	          System.out.println("Không có đánh giá nào được hiển thị.");
	      }

    }
    
    
    
    
    
    
    

    public void locDanhGia(int soSao) throws InterruptedException {
        try {
            String ochonsao = String.format("//span[contains(@class, 'filter-review__text') and contains(normalize-space(), '%d sao')]", soSao);
            WebElement filterButton = driver.findElement(By.xpath(ochonsao));
            filterButton.click();
            System.out.println("Thông tin đánh giá mong đợi: " + soSao + " sao!");
            Thread.sleep(3000);
            

            List<WebElement> allReviews = driver.findElements(By.xpath("//div[contains(@class, 'review-comment')]"));
            if (allReviews.isEmpty()) {
                System.out.println("⚠️ Không có đánh giá nào được tìm thấy cho " + soSao + " sao!");
                return;
            }

            WebElement firstReview = allReviews.get(0);
            try {
                WebElement ratingElement = firstReview.findElement(By.xpath(".//div[contains(@style, 'width')]"));
                String styleValue = ratingElement.getAttribute("style");
                int widthPercentage = Integer.parseInt(styleValue.replaceAll("[^0-9]", ""));
                int demsoSao = widthPercentage / 20;

                System.out.println("⭐ Đánh giá : " + demsoSao + " sao.");
                if (demsoSao == soSao) {
                    System.out.println("✅ Đánh giá đúng với số sao mong đợi!");
                } else {
                    System.out.println("❌ Đánh giá không đúng với số sao mong đợi!!");
                }
            } catch (Exception e) {
                System.out.println("⚠️ Lỗi khi đọc số sao: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("⚠️ Lỗi khi lọc đánh giá: " + e.getMessage());
            
        }
        String ochonsao2 = String.format("//span[contains(@class, 'filter-review__text') and contains(normalize-space(), '%d sao')]", soSao);
        WebElement filterButton = driver.findElement(By.xpath(ochonsao2));
        filterButton.click();
        Thread.sleep(3000);
        
    }
}


