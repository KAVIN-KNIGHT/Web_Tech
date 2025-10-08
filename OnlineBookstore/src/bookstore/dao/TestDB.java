package bookstore.dao;

public class TestDB {
    public static void main(String[] args) {
        try {
            if (DBConnection.getConnection() != null)
                System.out.println("✅ Database connection successful!");
        } catch (Exception e) {
            System.out.println("❌ Database connection failed!");
            e.printStackTrace();
        }
    }
}
