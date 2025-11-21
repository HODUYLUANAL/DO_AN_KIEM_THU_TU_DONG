package test_themgiohang;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class TC_TGH_V2 {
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
    

    @Test(priority = 2)
    public void TC_TGH_01() throws InterruptedException {
    	driver.get("https://tiki.vn/");
        Thread.sleep(30000);
        System.out.println("-o0o- Kiểm thử chức năng TC_TGH_01 -o0o-");
        closeAdPopup(driver);
    	Thread.sleep(2000);
        driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div/div[2]/div[3]/div[2]/div/span/div[1]/div")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[3]/button[2]")).click();
        Thread.sleep(4000);
        String pageContent1 = driver.findElement(By.tagName("body")).getText();
        
        if( pageContent1.contains("Thêm vào giỏ hàng thành công!"))  {
           System.out.println("Hiển thị thông báo thêm thành công ! - Đúng mong đợi");
        } else {
           System.out.println("Hiển thị thêm không thành công !");
        }
    }
    
    @Test(priority = 3)
    public void TC_TGH_02() throws InterruptedException {
    	driver.get("https://tiki.vn/");
        Thread.sleep(10000);
        System.out.println("-o0o- Kiểm thử chức năng TC_TGH_02 -o0o-");
        
        closeAdPopup(driver);
    	Thread.sleep(2000);
        
        driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div/div[2]/div[3]/div[2]/div/span/div[2]")).click();
        Thread.sleep(3000);
        for (int i = 0; i < 3; i++) {
            driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[1]/div/div/button[2]/img")).click();
            Thread.sleep(500);
        }
        Thread.sleep(1000);
        driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[3]/button[2]")).click();
        Thread.sleep(2000);
        
        String pageContent2 = driver.findElement(By.tagName("body")).getText();
        if( pageContent2.contains("Thêm vào giỏ hàng thành công!"))  {
           System.out.println("Hiển thị thêm giỏ hàng thành công ! - Đúng mong đợi ");
        } else {
           System.out.println("Hiển thị không thêm giỏ hàng thành công !");
        }
    }
    
    @Test(priority = 4)
    public void TC_TGH_03() throws InterruptedException {
    	driver.get("https://tiki.vn/");
        Thread.sleep(10000);
        System.out.println("-o0o- Kiểm thử chức năng TC_TGH_03 -o0o-");
        
        closeAdPopup(driver);
    	Thread.sleep(2000);
        
        driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div/div[2]/div[3]/div[2]/div/span/div[2]")).click();
        Thread.sleep(4000);
     
        driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[3]/button[2]")).click();
        Thread.sleep(2000);
     
        String pageContent3 = driver.findElement(By.tagName("body")).getText();
        if( pageContent3.contains("Thêm vào giỏ hàng thành công!"))  {
        	System.out.println("Hiển thị thêm giỏ hàng thành công sản phẩm 1 ! - Đúng mong đợi ");
        } else {
         System.out.println("Hiển thị không không thêm giỏ hàng thành công sản phẩm 1 !");
        }
      
        driver.findElement(By.xpath("/html/body/div[1]/div[2]/header/div/div/div[1]/a/img")).click();
        Thread.sleep(4000);
        
        closeAdPopup(driver);
        Thread.sleep(2000);
        
        driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div/div[2]/div[3]/div[2]/div/span/div[3]")).click();
        Thread.sleep(4000);
      
        driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[3]/button[2]")).click();
        Thread.sleep(2000);
        
        String pageContent31 = driver.findElement(By.tagName("body")).getText();
        if( pageContent31.contains("Thêm vào giỏ hàng thành công!"))  {
           System.out.println("Hiển thị thêm giỏ hàng thành công sản phẩm 2 ! - Đúng mong đợi ");
        } else {
           System.out.println("Hiển thị không thêm giỏ hàng thành công sản phẩm 2 !");
        }
    }
    
    @Test(priority = 1)
    public void TC_TGH_04 () throws InterruptedException {
    	driver.get("https://tiki.vn/");
    	Thread.sleep(10000);
    	System.out.println("-o0o- Kiểm thử chức năng TC_TGH_04 -o0o-");
    	closeAdPopup(driver);
    	Thread.sleep(2000);
        driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div/div[2]/div[3]/div[2]/div/span/div[1]")).click();
        Thread.sleep(3000);
       
        driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[3]/button[2]")).click();
        Thread.sleep(4000);
        
        String pageContent4 = driver.findElement(By.tagName("body")).getText();
    	if( pageContent4.contains("Đăng nhập"))  {
            System.out.println("Hiển thị thông báo đăng nhập hoặc tạo tài khoản ! - Đúng mong đợi");
        } else {
            System.out.println("Hiển thị không đúng mong đợi !");
        }
    }
    
    @Test(priority = 5)
    public void TC_TGH_05() throws InterruptedException {
    	driver.get("https://tiki.vn/");
    	Thread.sleep(10000);
    	System.out.println("-o0o- Kiểm thử chức năng TC_TGH_05 -o0o-");
    	closeAdPopup(driver);
    	Thread.sleep(2000);
    	
        driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div/div[2]/div[3]/div[2]/div/span/div[5]")).click();
        Thread.sleep(3000);
        
        for (int i = 0; i < 4; i++) {  
            driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[1]/div/div/button[2]/img")).click();  
            Thread.sleep(500); 
        }
        Thread.sleep(1000); 
        
        driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[3]/button[2]")).click();
        Thread.sleep(3000);

        String pageContent51  = driver.findElement(By.tagName("body")).getText();
        if( pageContent51.contains("Thêm vào giỏ hàng thành công!"))  {
        	System.out.println("Hiển thị thêm thành công !");}
        else {System.out.println("Thêm giỏ hàng không thành công ! - Đúng mong đợi");
        }
        Kiemtra_SLconlai(driver);
    }
    
    @Test(priority = 6)
    public void TC_TGH_06() throws InterruptedException {
       driver.get("https://tiki.vn/");
   	Thread.sleep(10000);
   	System.out.println("-o0o- Kiểm thử chức năng TC_TGH_06 -o0o-");
   	closeAdPopup(driver);
   	Thread.sleep(2000);
   	
       driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div/div[2]/div[3]/div[2]/div/span/div[2]")).click();
       Thread.sleep(3000);
       
       for (int i = 0; i < 5; i++) {  
           driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[1]/div/div/button[2]/img")).click();  
           Thread.sleep(10); 
       }
       Thread.sleep(1000); 
       
       driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[3]/button[2]")).click();
       Thread.sleep(3000);
       
       String pageContent61  = driver.findElement(By.tagName("body")).getText();
       if( pageContent61.contains("Thêm vào giỏ hàng thành công!"))  {
       	System.out.println("Hiển thị thêm thành công !");}
       else {System.out.println("Thêm giỏ hàng không thành công ! - Đúng mong đợi");
       }
       Kiemtra_SLmuatoida(driver);
    }

    
    //-----------------------------------------------------------------------------------------//
    public void closeAdPopup(WebDriver driver) throws InterruptedException {
    	try {
            WebElement closePopup = driver.findElement(By.xpath("//img[@alt='close-icon']"));
            closePopup.click();
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("Không có popup quảng cáo");
        }
    }
    
    public void Kiemtra_SLconlai(WebDriver driver) throws InterruptedException {
        try {
        	String pageContent5  = driver.findElement(By.tagName("body")).getText();
            if (pageContent5.contains("4")) {
                System.out.println("Hiển thị số lượng còn lại của sản phẩm này là 4 ! - Đúng mong đợi ");
            } else {
                System.out.println("Hiển thị không đúng như mong đợi !");
            }
        } catch (Exception e) {
            System.out.println("Không tìm thấy thông báo lỗi!");
        }
    }
    
    public void Kiemtra_SLmuatoida(WebDriver driver) throws InterruptedException {
        try {
        	String pageContent5  = driver.findElement(By.tagName("body")).getText();
            if (pageContent5.contains("5")) {
                System.out.println("Hiển thị số lượng mua tối đa cho sản phẩm này là 5 ! - Đúng mong đợi ");
            } else {
                System.out.println("Hiển thị không đúng như mong đợi !");
            }
        } catch (Exception e) {
            System.out.println("Không tìm thấy thông báo lỗi!");
        }
    }
    

}


