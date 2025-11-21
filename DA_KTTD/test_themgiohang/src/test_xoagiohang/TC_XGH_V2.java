package test_xoagiohang;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
public class TC_XGH_V2 {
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
        Thread.sleep(40000);
        closeAdPopup(driver);
        Thread.sleep(2000);
        System.out.println("-o0o- Kiểm thử chức năng TC_XGH_01 -o0o-");
        
        //nhấn vào biểu tượng giỏ hàng 
        driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[2]/div[1]/div[2]/div[3]/a/div/div/img")).click();
        Thread.sleep(3000);

        //kiểm tra giỏ hàng có trống không 
        if (isCartEmpty(driver)) {
    	    System.out.println("Giỏ hàng đang trống.");
    	} else {
    	    System.out.println("Giỏ hàng có sản phẩm.");
    	}
         //lấy số lượng trc xóa
         int soLuong1Truoc = Integer.parseInt(driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[2]/div[1]/div[2]/div[3]/a/div/div/span")).getText());
         System.out.println("Số lượng sản phẩm trong giỏ hàng trước khi xóa là: "+ soLuong1Truoc +" sản phẩm ");
         //nhấn vào icon thùng rác để xóa 
         driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[1]/div[5]/img")).click();
         Thread.sleep(2000);
         // Kiểm tra nếu trang có chứa "Xóa sản phẩm ?"
         driver.findElement(By.cssSelector("div.dialog-control__button--secondary")).click();
         Thread.sleep(3000);
         //lấy số lượng sau xóa
         int soLuong1Sau = Integer.parseInt(driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[2]/div[1]/div[2]/div[3]/a/div/div/span")).getText());
         System.out.println("Số lượng sản phẩm trong giỏ hàng sau khi xóa là: "+ soLuong1Sau +" sản phẩm ");
         //Kiểm tra nếu số lượng giảm đi 1
         if (soLuong1Sau == soLuong1Truoc - 1) {
             System.out.println("Sản phẩm được xóa thành công TC_XGH_01 !");
         } else {
             System.out.println("Sản phẩm được xóa không thành công TC_XGH_01 !");
         } 
    }
    @Test
    public void TC_XGH_02() throws InterruptedException {
    	driver.get("https://tiki.vn/");
        Thread.sleep(10000);
        closeAdPopup(driver);
        Thread.sleep(2000);
        System.out.println("-o0o- Kiểm thử chức năng TC_XGH_02 -o0o-");
        //nhấn vào biểu tượng giỏ hàng 
        driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[2]/div[1]/div[2]/div[3]/a/div/div/img")).click();
        Thread.sleep(3000);
        //kiểm tra giỏ hàng có trống không 
        if (isCartEmpty(driver)) {
    	    System.out.println("Giỏ hàng đang trống.");
    	} else {
    	    System.out.println("Giỏ hàng có sản phẩm.");
    	}
        //lấy số lượng trc xóa
        int soLuong2Truoc = Integer.parseInt(driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[2]/div[1]/div[2]/div[3]/a/div/div/span")).getText());
        System.out.println("Số lượng sản phẩm trong giỏ hàng trước khi xóa là: "+soLuong2Truoc+" sản phẩm ");
         //chọn sp1 
        driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[1]/div[1]/label/span")).click();
        Thread.sleep(2000);
         //chọn sp2
         driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[2]/div[2]/div/div[1]/label/span")).click();
         Thread.sleep(2000);
         //nhấn xóa
         driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[1]/img")).click();
         Thread.sleep(2000);
         // Kiểm tra nếu trang có chứa "Xóa sản phẩm ?"
         driver.findElement(By.cssSelector("div.dialog-control__button--secondary")).click();
         Thread.sleep(3000);
         //lấy số lượng sau xóa
         int soLuong2Sau = Integer.parseInt(driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[2]/div[1]/div[2]/div[3]/a/div/div/span")).getText());
         System.out.println("Số lượng sản phẩm trong giỏ hàng sau khi xóa là: "+ soLuong2Sau +" sản phẩm ");
         // Kiểm tra nếu số lượng giảm đi 2
         if (soLuong2Sau == soLuong2Truoc - 2) {
             System.out.println("Sản phẩm được xóa thành công TC_XGH_02 !");
         } else {
             System.out.println("Sản phẩm được xóa không thành công TC_XGH_02 !");
         }
    }
    @Test
    public void TC_XGH_03() throws InterruptedException {
    	driver.get("https://tiki.vn/");
        Thread.sleep(10000);
        try {
            WebElement closePopup = driver.findElement(By.xpath("//img[@alt='close-icon']"));
            closePopup.click();
            Thread.sleep(2000);
        } catch (NoSuchElementException e) {
            System.out.println("Không có popup quảng cáo");
        }
        System.out.println("-o0o- Kiểm thử chức năng TC_XGH_03 -o0o-");
      //nhấn vào biểu tượng giỏ hàng 
        driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[2]/div[1]/div[2]/div[3]/a/div/div/img")).click();
        Thread.sleep(3000);
        closeAdPopup(driver);
        Thread.sleep(2000);
        //số lượng trước xóa
        int soLuong3truoc = Integer.parseInt(driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[2]/div[1]/div[2]/div[3]/a/div/div/span")).getText());
        System.out.println("Số lượng sản phẩm trong giỏ hàng trước khi xóa là: "+ soLuong3truoc +" sản phẩm ");
        //Nhấn vào nút chọn tất cả 
        driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[1]/label/span[1]")).click();
        Thread.sleep(2000);
         //nhấn vào icon thùng rác để xóa tất cả
         driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[1]/img")).click();
         Thread.sleep(2000);
         // Kiểm tra nếu trang có chứa "Xóa sản phẩm ?"
         driver.findElement(By.cssSelector("div.dialog-control__button--secondary")).click();
         Thread.sleep(3000);
         // Kiểm tra nếu số lượng sp là 0
         int soLuong3sau = Integer.parseInt(driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[2]/div[1]/div[2]/div[3]/a/div/div/span")).getText());
         System.out.println("Số lượng sản phẩm trong giỏ hàng sau khi xóa là: "+ soLuong3sau +" sản phẩm ");
         if (soLuong3sau == 0) {
             System.out.println("Sản phẩm được xóa thành công TC_XGH_03 !");
         } else {
             System.out.println("Sản phẩm được xóa không thành công TC_XGH_03 !");
         }
    }
    public boolean isCartEmpty(WebDriver driver) {
    	try {        
	        WebElement emptyMessage = driver.findElement(By.xpath("//p[contains(@class, 'empty__message1')]"));
	        return emptyMessage.isDisplayed();
	    } catch (NoSuchElementException e) {       
	        return false;
	    }
	
	}
    public void closeAdPopup(WebDriver driver) throws InterruptedException {
    	try {
            WebElement closePopup = driver.findElement(By.xpath("//img[@alt='close-icon']"));
            closePopup.click();
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("Không có popup quảng cáo");
        }
    }
    

}
