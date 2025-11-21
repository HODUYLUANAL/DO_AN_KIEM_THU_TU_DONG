package test_xoagiohang;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_XGH {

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
            Thread.sleep(30000);
//////TC_XGH_01
            //nhấn vào biểu tượng giỏ hàng 
            driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[2]/div[1]/div[2]/div[3]/a/div/div/img")).click();
            Thread.sleep(3000);
            //lấy số lượng trc xóa
            int soLuong1Truoc = Integer.parseInt(driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[2]/div[1]/div[2]/div[3]/a/div/div/span")).getText());
            //chọn sp 1 
             driver.findElement(By.xpath("//span[contains(@class, 'checkbox-fake')]")).click();
	         Thread.sleep(2000);
	         //nhấn vào icon thùng rác để xóa 
	         driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[1]/div[5]/img")).click();
	         Thread.sleep(2000);

	         // Kiểm tra nếu trang có chứa "Xóa sản phẩm ?"
	         driver.findElement(By.cssSelector("div.dialog-control__button--secondary")).click();
	         Thread.sleep(2000);
	         //lấy số lượng sau xóa
	         int soLuong1Sau = Integer.parseInt(driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[2]/div[1]/div[2]/div[3]/a/div/div/span")).getText());
	         // Kiểm tra nếu số lượng giảm đi 1
	         if (soLuong1Sau == soLuong1Truoc - 1) {
	             System.out.println("Sản phẩm được xóa thành công TC_XGH_01 !");
	         } else {
	             System.out.println("Sản phẩm được xóa không thành công TC_XGH_01 !");
	         }
	         
////TC_XGH_02
	            //nhấn vào biểu tượng giỏ hàng 
	            driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[2]/div[1]/div[2]/div[3]/a/div/div/img")).click();
	            Thread.sleep(3000);
	            //lấy số lượng trc xóa
	            int soLuong2Truoc = Integer.parseInt(driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[2]/div[1]/div[2]/div[3]/a/div/div/span")).getText());
		         //chonsp1
		         driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[1]/div[1]/label/span")).click();
		         Thread.sleep(2000);
		         //chọn sp2
		         driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[2]/div/div[1]/div[2]/div[2]/div[1]/label/span")).click();
		         Thread.sleep(2000);
		         //nhấn xóa
		         driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[1]/img")).click();
		         Thread.sleep(2000);
		         // Kiểm tra nếu trang có chứa "Xóa sản phẩm ?"
		         driver.findElement(By.cssSelector("div.dialog-control__button--secondary")).click();
		         Thread.sleep(2000);
		         //lấy số lượng sau xóa
		         int soLuong2Sau = Integer.parseInt(driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[2]/div[1]/div[2]/div[3]/a/div/div/span")).getText());
		         // Kiểm tra nếu số lượng giảm đi 2
		         if (soLuong2Sau == soLuong2Truoc - 2) {
		             System.out.println("Sản phẩm được xóa thành công TC_XGH_02 !");
		         } else {
		             System.out.println("Sản phẩm được xóa không thành công TC_XGH_02 !");
		         }
		     
//TC_XGH_03
	            //nhấn vào biểu tượng giỏ hàng 
	            driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[2]/div[1]/div[2]/div[3]/a/div/div/img")).click();
	            Thread.sleep(3000);
	            //Nhấn vào nút chọn tất cả 
	            driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[1]/label/span[1]")).click();
		        Thread.sleep(2000);
		         //nhấn vào icon thùng rác để xóa tất cả
		         driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[1]/div[1]/img")).click();
		         Thread.sleep(2000);
		         // Kiểm tra nếu trang có chứa "Xóa sản phẩm ?"
		         driver.findElement(By.cssSelector("div.dialog-control__button--secondary")).click();
		         Thread.sleep(2000);
		         // Kiểm tra nếu số lượng sp là 0
		         int soLuong3 = Integer.parseInt(driver.findElement(By.xpath("//*[@id=\"main-header\"]/div/div/div[2]/div[1]/div[2]/div[3]/a/div/div/span")).getText());
		         if (soLuong3 == 0) {
		             System.out.println("Sản phẩm được xóa thành công TC_XGH_03 !");
		         } else {
		             System.out.println("Sản phẩm được xóa không thành công TC_XGH_03 !");
		         }
		         
        } catch (InterruptedException e) {
            e.printStackTrace(); // Xử lý ngoại lệ khi `Thread.sleep()` bị gián đoạn
        } finally {
            // Đóng trình duyệt sau khi hoàn thành
            driver.quit();
        }
	}

}
