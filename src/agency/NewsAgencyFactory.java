package agency;

public class NewsAgencyFactory {
    public NewsAgency createAgency(String type) {
        switch (type.toUpperCase()) {
            case "CNN":
                return new CNNAgency();
            case "BBC":
                return new BBCAgency();
            case "JSON":
                return new JSONNewsAdapter(); // Adapter cho nguồn tin ngoài
            case "FF"://thêm cơ quan báo chí
            	return new FFAgency();
            default:
                throw new IllegalArgumentException("Unknown agency type: " + type);
        }
    }
}
