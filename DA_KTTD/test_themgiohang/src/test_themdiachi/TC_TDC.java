package test_themdiachi;

import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TC_TDC {
    WebDriver driver;

    @BeforeClass
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    @Test
    public void ReadFromJson() throws IOException, ParseException, InterruptedException {
    	// Đọc file JSON từ đường dẫn
        FileReader reader = new FileReader("D:\\dulieu.json", StandardCharsets.UTF_8);

        // Khởi tạo JSON Parser
        JSONParser jsonParser = new JSONParser();
        
        // Phân tích file JSON
        Object obj = jsonParser.parse(reader);
        
        // Ép kiểu sang JSONObject
        JSONObject empjsonobj = (JSONObject) obj;
        
        
        try {
	    	driver.manage().window().maximize();
	    	driver.get("https://tiki.vn/"); 
	    	Thread.sleep(30000);
	    	//tắt pop up
	    	driver.findElement(By.xpath("//img[@alt='close-icon']")).click();
	        Thread.sleep(3000);
	        //
	        driver.findElement(By.xpath("/html/body/div[1]/div[2]/header/div/div/div[2]/div[2]/div[2]/div/div")).click();
	        Thread.sleep(3000);
	        
	        driver.findElement(By.xpath("//span[text()='Chọn khu vực giao hàng khác']")).click();
	        Thread.sleep(3000);
	 
	      //------------------------------------------------------hienthi
	        
	        //Kiem tra hien thi label
	        String pageContent11 = driver.findElement(By.tagName("body")).getText();
	        if( pageContent11.contains("Tỉnh/Thành phố"))  {
	        	System.out.println("Label 'Tỉnh/Thành phố' hiển thị đúng");
	        } else {
	         System.out.println("Label 'Tỉnh/Thành phố' hiển thị không đúng");
	        }
	        
	        String pageContent12 = driver.findElement(By.tagName("body")).getText();
	        if( pageContent12.contains("Quận/Huyện"))  {
	        	System.out.println("Label 'Quận/Huyện' hiển thị đúng");
	        } else {
	         System.out.println("Label 'Quận/Huyện' hiển thị không đúng");
	        }
	        String pageContent13 = driver.findElement(By.tagName("body")).getText();
	        if( pageContent13.contains("Phường/Xã"))  {
	        	System.out.println("Label 'Phường/Xã' hiển thị đúng");
	        } else {
	         System.out.println("Label 'Phường/Xã' hiển thị không đúng");
	        }
	        System.out.println("------------------------");
	       //placeholder
	        String pageContent14 = driver.findElement(By.tagName("body")).getText();
	        if( pageContent14.contains("Vui lòng chọn tỉnh/thành phố"))  {
	        	System.out.println("Placeholder 'Vui lòng chọn tỉnh/thành phố' hiển thị đúng");
	        } else {
	         System.out.println("Placeholder 'Vui lòng chọn tỉnh/thành phố' hiển thị không đúng");
	        }
	        
	        String pageContent15 = driver.findElement(By.tagName("body")).getText();
	        if( pageContent15.contains("Vui lòng chọn quận/huyện"))  {
	        	System.out.println("Placeholder 'Vui lòng chọn quận/huyện' hiển thị đúng");
	        } else {
	         System.out.println("Placeholder 'Vui lòng chọn quận/huyện' hiển thị không đúng");
	        }
	        String pageContent16 = driver.findElement(By.tagName("body")).getText();
	        if( pageContent16.contains("Vui lòng chọn phường/xã"))  {
	        	System.out.println("Placeholder 'Vui lòng chọn phường/xã' hiển thị đúng");
	        } else {
	         System.out.println("Placeholder 'Vui lòng chọn phường/xã' hiển thị không đúng");
	        }
	        System.out.println("------------------------");
	        
	       //------------------------------------------------------hienthi
	        JSONArray array = (JSONArray) empjsonobj.get("info");
			// Duyệt qua từng phần tử trong mảng
	        for (int i = 0; i < array.size(); i++) {
	            JSONObject info = (JSONObject) array.get(i);
	
	            String thanhpho = (String) info.get("thanhpho");
	            String quan = (String) info.get("quan");
	            String phuong = (String) info.get("phuong");
	           
	
	            // In thông tin ra màn hình
	            System.out.println("Thông tin TC_TDC_" + (i+1) + " mong đợi nhập là...");
	            System.out.println("Tỉnh/Thành phố: " + thanhpho);
	            System.out.println("Quận/Huyện: " + quan);
	            System.out.println("Phường/Xã: " + phuong);
	            
	//        //------------------------------------------------------ loinhap   
	//          
	            System.out.println("Thông tin TC_TDC_" + (i+1) + ":");
	            //Nhập thanh pho 
	            WebElement oTinhThanhPho = driver.findElement(By.xpath("//input[@id='react-select-2-input']"));
	            Thread.sleep(1000);
	            oTinhThanhPho.sendKeys(thanhpho);
	            Thread.sleep(1000);
	            oTinhThanhPho.sendKeys(Keys.ENTER);
	            Thread.sleep(3000);
	            String pageContent21 = driver.findElement(By.tagName("body")).getText();
	            if( pageContent21.contains("Không có dữ liệu"))  {
	            	System.out.println("Dữ liệu " + thanhpho +" hiển thị lỗi 'Không có dữ liệu'! và dừng quá trình ");
	            	oTinhThanhPho.clear();
	            	continue;
	            } else {
	             System.out.println("Hiển thị " + thanhpho + " đúng mong đợi !");
	            }
	            //Nhập quan/huyen
	            WebElement oQuanHuyen = driver.findElement(By.xpath("//input[@id='react-select-3-input']"));
	            Thread.sleep(1000);
	            oQuanHuyen.sendKeys(quan);
	            Thread.sleep(1000);
	            oQuanHuyen.sendKeys(Keys.ENTER);
	            Thread.sleep(3000);
	            String pageContent22 = driver.findElement(By.tagName("body")).getText();
	            if( pageContent22.contains("Không có dữ liệu"))  {
	            	System.out.println("Dữ liệu " + quan +" hiển thị lỗi 'Không có dữ liệu'! và dừng quá trình ");
	            	oTinhThanhPho.clear();
	            	oQuanHuyen.clear();
	            	continue;
	            } else {
	             System.out.println("Hiển thị " + quan + " đúng mong đợi !");
	            }
	            //Nhap Phuong/xa
	            WebElement oPhuongXa = driver.findElement(By.xpath("//input[@id='react-select-4-input']"));
	            oPhuongXa.sendKeys(phuong);
	            Thread.sleep(1000);
	            oPhuongXa.sendKeys(Keys.ENTER);
	            Thread.sleep(3000);
	            String pageContent23 = driver.findElement(By.tagName("body")).getText();
	            if( pageContent23.contains("Không có dữ liệu"))  {
	            	System.out.println("Dữ liệu "+ phuong +" hiển thị lỗi 'Không có dữ liệu'! và dừng quá trình ");
	            	oTinhThanhPho.clear();
	            	oQuanHuyen.clear();
	            	oPhuongXa.clear();
	            	continue;
	            } else {
	             System.out.println("Hiển thị " + phuong + " đúng mong đợi !");		          
	            }
	            //nút giao đến địa chỉ này 
	            WebElement button = driver.findElement(By.cssSelector("button[data-view-id='header_location_picker_save']"));
	            button.click();
	            Thread.sleep(4000);
	            String pageContent24 = driver.findElement(By.tagName("body")).getText();
	            if( pageContent24.contains("Q. Tân Phú, P. Tây Thạnh, Hồ Chí Minh"))  {
	            	System.out.println("Hiển thị đúng địa chỉ mong đợi !");
	            } else {
	             System.out.println("Hiển thị không đúng địa chỉ mong đợi !");		          
	            }
	            System.out.println("---------------------------------------------------");
	        }//vòng lặp for

        } catch (InterruptedException e) {
            e.printStackTrace(); // Xử lý ngoại lệ khi `Thread.sleep()` bị gián đoạn
        } finally {
            // Đóng trình duyệt sau khi hoàn thành
            driver.quit();
        }
    }
}
