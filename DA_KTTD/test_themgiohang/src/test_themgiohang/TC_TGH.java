package test_themgiohang;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_TGH {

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
            
//TC_TGH_01
            Thread.sleep(30000);
            //nhấn vào sản phẩm để xem thông tin 
            driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div/div[2]/div[3]/div[2]/div/span/div[1]/div/a/span/div[1]/div[3]/picture/img")).click();
            Thread.sleep(3000);
            //Nhấn vào nút thêm vào giỏ hàng với số lượng 1
            driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[3]/button[2]")).click();
            Thread.sleep(4000);
            //Kiểm tra hiển thị 
	            String pageContent1 = driver.findElement(By.tagName("body")).getText();
	            if( pageContent1.contains("Thêm vào giỏ hàng thành công!"))  {
	               System.out.println("Hiển thị thành công TC_TGH_01 !");
	            } else {
	               System.out.println("Hiển thị không thành công TC_TGH_01 !");
	            }
	            
	        //Quay về trang chủ
	        driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[1]/a/img")).click();
	        Thread.sleep(3000);
            
//TC_TGH_02
        	Thread.sleep(30000);
        	//nhấn vào sản phẩm để xem thông tin 
            driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div/div[2]/div[3]/div[2]/div/span/div[1]/div/a/span/div[1]/div[3]/picture/img")).click();
            Thread.sleep(3000);
            //Nhấn vào nút thêm số lượng
            for (int i = 0; i < 3; i++) {  
                driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[1]/div/div/button[2]/img")).click();  
                Thread.sleep(500); 
            }
            Thread.sleep(1000); 
            //Nhấn vào nút thêm vào giỏ hàng
            driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[3]/button[2]")).click();
            Thread.sleep(2000);
            //Kiểm tra hiển thị 
            String pageContent2 = driver.findElement(By.tagName("body")).getText();
            if( pageContent2.contains("Thêm vào giỏ hàng thành công!"))  {
               System.out.println("Hiển thị thêm giỏ hàng thành công TC_TGH_02 !");
            } else {
               System.out.println("Hiển thị không thêm giỏ hàng thành công TC_TGH_02 !");
            }
            
            //Quay về trang chủ
            driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[1]/a/img")).click();
            Thread.sleep(3000);
            
//TC_TGH_03
        	Thread.sleep(30000);
            //Nhấn vào sản phẩm để xem thông tin 
            driver.findElement(By.xpath("/html/body/div[1]/div[2]/main/div/div/div[2]/div[9]/div[2]/div/span/div[1]")).click();
            Thread.sleep(3000);
          //Nhấn vào nút thêm vào giỏ hàng với số lượng 1
            driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[3]/button[2]")).click();
            Thread.sleep(2000);
          //Kiểm tra hiển thị 
            String pageContent3 = driver.findElement(By.tagName("body")).getText();
            if( pageContent3.contains("Thêm vào giỏ hàng thành công!"))  {
            	System.out.println("Hiển thị thêm giỏ hàng thành công TC_TGH_03 sản phẩm 1 !");
            } else {
             System.out.println("Hiển thị không không thêm giỏ hàng thành công TC_TGH_03 sản phẩm 1 !");
            }
          //về trang chủ 
            driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[1]/a/img")).click();
            Thread.sleep(3000);
            
          //Nhấn vào sản phẩm để xem thông tin 
            driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div/div[2]/div[4]/div[2]/div/span/div[3]")).click();
            Thread.sleep(3000);
          //Nhấn vào nút thêm vào giỏ hàng với số lượng 1
            driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[3]/button[2]")).click();
            Thread.sleep(2000);
            
          //Kiểm tra hiển thị 
            String pageContent31 = driver.findElement(By.tagName("body")).getText();
            if( pageContent31.contains("Thêm vào giỏ hàng thành công!"))  {
               System.out.println("Hiển thị thêm giỏ hàng thành công TC_TGH_03 sản phẩm 2 !");
            } else {
               System.out.println("Hiển thị không thêm giỏ hàng thành công TC_TGH_03 sản phẩm 2 !");
            }
        	
            //Quay về trang chủ
            driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[1]/a/img")).click();
            Thread.sleep(3000);
            //TC_TGH_04
        	Thread.sleep(2000);
        	//nhấn vào sản phẩm để xem thông tin 
            driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div/div[2]/div[3]/div[2]/div/span/div[1]/div/a/span/div[1]/div[3]/picture/img")).click();
            Thread.sleep(3000);
           //Nhấn vào nút thêm vào giỏ hàng với số lượng 1
            driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[3]/button[2]")).click();
            Thread.sleep(4000);
            //Kiểm tra hiển thị 
            String pageContent4 = driver.findElement(By.tagName("body")).getText();
        	if( pageContent4.contains("Đăng nhập"))  {
                System.out.println("Hiển thị đăng nhập hoặc tạo tài khoản  TC_TGH_04 !");
            } else {
                System.out.println("Hiển thị không thành công TC_TGH_04 !");
            }
        	
        	//Quay về trang chủ
            driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[1]/a/img")).click();
            Thread.sleep(3000);
            //TC_TGH_05
        	Thread.sleep(30000);
        	//nhấn vào sản phẩm để xem thông tin 
            driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div/div[2]/div[4]/div[2]/div/span/div[1]/div/a/span/div[1]/div[3]/picture/img")).click();
            Thread.sleep(3000);
            //Nhấn vào nút thêm số lượng
            for (int i = 0; i < 6; i++) {  
                driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[1]/div/div/button[2]/img")).click();  
                Thread.sleep(500); 
            }
            Thread.sleep(1000); 
            //Nhấn vào nút thêm vào giỏ hàng
            driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[3]/button[2]")).click();
            Thread.sleep(3000);
            //Kiểm tra hiển thị 
            String pageContent5  = driver.findElement(By.tagName("body")).getText();
            String pageContent51  = driver.findElement(By.tagName("body")).getText();
            if( pageContent51.contains("Thêm vào giỏ hàng thành công!"))  {
            	System.out.println("Hiển thị thành công TC_TGH_05 !");}
            if (pageContent5.contains("5")) {
                System.out.println("Hiển thị số lượng trong kho không đủ TC_TGH_05 !");
            } else {
                System.out.println("Hiển thị không thành công TC_TGH_05 !");
            }
            
            //Quay về trang chủ
            driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[1]/a/img")).click();
            Thread.sleep(3000);
            //TC_TGH_06
        	Thread.sleep(30000);
        	//nhấn vào sản phẩm để xem thông tin 
            driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div/div[2]/div[4]/div[2]/div/span/div[1]/div/a/span/div[1]/div[3]/picture/img")).click();
            Thread.sleep(3000);
            //Nhấn vào nút thêm số lượng
            for (int i = 0; i < 9; i++) {  
                driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[1]/div/div/button[2]/img")).click();  
                Thread.sleep(10); 
            }
            Thread.sleep(1000); 
            //Nhấn vào nút thêm vào giỏ hàng
            driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[3]/button[2]")).click();
            Thread.sleep(3000);
            //Kiểm tra hiển thị 
            String pageContent6  = driver.findElement(By.tagName("body")).getText();
            String pageContent61  = driver.findElement(By.tagName("body")).getText();
            if( pageContent61.contains("Thêm vào giỏ hàng thành công!"))  {
            	System.out.println("Hiển thị thành công TC_TGH_05 !");}
            if (pageContent6.contains("5")) {
                System.out.println("Hiển thị số lượng mua tối đa cho sản phẩm TC_TGH_06 !");
            } else {
                System.out.println("Hiển thị không thành công TC_TGH_06 !");
            }
            
        } catch (InterruptedException e) {
            e.printStackTrace(); // Xử lý ngoại lệ khi `Thread.sleep()` bị gián đoạn
        } finally {
            // Đóng trình duyệt sau khi hoàn thành
            driver.quit();
        }

	}

}


		
