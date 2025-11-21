package test_xemthongtin;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class TC_XCT_01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Định vị đường dẫn đến ChromeDriver
        System.setProperty("webdriver.chrome.driver", "c:\\chromedriver.exe");

        // Khởi tạo trình duyệt Chrome
        WebDriver driver = new ChromeDriver();
        try {
            // Mở rộng cửa sổ trình duyệt
            driver.manage().window().maximize();
         // Điều hướng đến trang đăng nhập
            driver.navigate().to("https://tiki.vn/");

            // Chờ trang tải xong
            Thread.sleep(30000);
            
            //nhấn vào sản phẩm để xem thông tin 
            driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div/div[2]/div[4]/div[2]/div/span/div[1]")).click();
            Thread.sleep(3000);

            // Kiểm tra xem thông báo hiển thị có thành công không
            WebElement thongBao = driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[1]/div[1]/div[2]/div/div[1]")); 
            if (thongBao.isDisplayed()) {
                System.out.println("Hiển thị thành công!");
            } else {
                System.out.println("Hiển thị không thành công!");
            }
        } catch (InterruptedException e) {
            e.printStackTrace(); // Xử lý ngoại lệ khi `Thread.sleep()` bị gián đoạn
        } finally {
            // Đóng trình duyệt sau khi hoàn thành
            driver.quit();
        }
	}

}
