package data;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import dal.DatabaseConnection;
import java.sql.Connection;

// Test class for DatabaseConnection Singleton Pattern
// Requirement: Verify DatabaseConnection strictly follows Singleton pattern

public class DatabaseConnectionTest {
    
    private DatabaseConnection dbConnection;
    
    @BeforeEach
    public void setUp() {
        dbConnection = DatabaseConnection.getInstance();
    }
    
    @Test
    @DisplayName("Singleton Pattern - getInstance() returns non-null instance")
    public void testGetInstanceNotNull() {
        DatabaseConnection instance = DatabaseConnection.getInstance();
        assertNotNull(instance, "DatabaseConnection.getInstance() should not return null");
    }
    
    @Test
    @DisplayName("Singleton Pattern - Multiple calls return same instance")
    public void testSingletonPattern() {
        DatabaseConnection instance1 = DatabaseConnection.getInstance();
        DatabaseConnection instance2 = DatabaseConnection.getInstance();
        DatabaseConnection instance3 = DatabaseConnection.getInstance();
        
        assertSame(instance1, instance2, 
            "First and second getInstance() calls should return same instance");
        assertSame(instance2, instance3, 
            "Second and third getInstance() calls should return same instance");
        assertSame(instance1, instance3, 
            "First and third getInstance() calls should return same instance");
    }
    
    @Test
    @DisplayName("Database connection object should not be null")
    public void testConnectionNotNull() {
        Connection conn = dbConnection.getConnection();
        assertNotNull(conn, "Database connection should not be null");
    }
    
    @Test
    @DisplayName("Connection should be valid and open")
    public void testConnectionIsValid() {
        Connection conn = dbConnection.getConnection();
        assertDoesNotThrow(() -> {
            assertTrue(conn.isValid(2), "Connection should be valid within 2 seconds timeout");
        }, "Connection validity check should not throw exception");
    }
}