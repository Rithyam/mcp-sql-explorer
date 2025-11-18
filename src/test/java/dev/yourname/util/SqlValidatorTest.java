package dev.yourname.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SqlValidatorTest {

    @Test
    public void testSelectAddsLimit() {
        String sql = "SELECT id, name FROM customers";
        String out = SqlValidator.sanitizeAndEnsureLimit(sql);
        assertNotNull(out);
        assertTrue(out.toUpperCase().contains("LIMIT"));
    }

    @Test
    public void testPreventUpdate() {
        String bad = "UPDATE customers SET name='x'";
        assertThrows(IllegalArgumentException.class, () -> SqlValidator.sanitizeAndEnsureLimit(bad));
    }

    @Test
    public void testMultipleStatementsBlocked() {
        String bad = "SELECT 1; DROP TABLE customers;";
        assertThrows(IllegalArgumentException.class, () -> SqlValidator.sanitizeAndEnsureLimit(bad));
    }

    @Test
    public void testCommentsRemoved() {
        String sql = "-- comment\nSELECT * FROM products";
        String out = SqlValidator.sanitizeAndEnsureLimit(sql);
        assertNotNull(out);
        assertTrue(out.trim().toUpperCase().startsWith("SELECT"));
    }
}
