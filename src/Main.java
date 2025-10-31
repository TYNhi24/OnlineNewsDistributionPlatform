import agency.BBCAgency;
//import agency.CNNAgency;
import agency.FFAgency;
import agency.JSONNewsAdapter;
import agency.NewsAgencyFactory;
import subscriber.Subscriber;


public class Main {

	public static void main(String[] args) {
		//FACTORY METHOD
        NewsAgencyFactory factory = new NewsAgencyFactory();
      //  CNNAgency cnn = (CNNAgency) factory.createAgency("CNN");
        BBCAgency bbc = (BBCAgency) factory.createAgency("BBC");
        JSONNewsAdapter jsonAgency = (JSONNewsAdapter) factory.createAgency("JSON");
        
        FFAgency ff =(FFAgency) factory.createAgency("FF");
        // OBSERVER PATTERN 
        // Tạo các người đọc - các Observer
        Subscriber nhi = new Subscriber("Nhi");
        Subscriber aa = new Subscriber("AA");

        // Đăng ký Observer cho các cơ quan báo chí
        ff.attach(nhi);         
        bbc.attach(aa);          
        jsonAgency.attach(nhi);   
        jsonAgency.attach(aa);    

        // ADAPTER PATTERN
        // JSONNewsAdapter chuyển đổi dữ liệu JSON từ nguồn ngoài sang định dạng nội bộ

        // Các cơ quan đăng tin tức
        ff.publishNews("tech", "iPhone 17 Launch", "Apple introduces iPhone 17 with foldable screen!");
        bbc.publishNews("business", "iPhone Sales", "BBC reports record-breaking iPhone 17 sales worldwide.");
        jsonAgency.publishNews("review", "iPhone Review", "External JSON API: Detailed review of iPhone 17 Pro Max");

        // Kết quả là Nhi và AA nhận được thông báo từ quan họ theo dõi
	}

}
