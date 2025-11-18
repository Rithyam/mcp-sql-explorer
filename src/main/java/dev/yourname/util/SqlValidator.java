package dev.yourname.util;

import java.util.regex.Pattern;

public class SqlValidator {
    // Forbidden keywords (whole-word check)
    private static final String[] FORBIDDEN = {
            "INSERT", "UPDATE", "DELETE", "DROP", "ALTER", "TRUNCATE", "CREATE", "GRANT", "REVOKE"
    };

    // Must start with SELECT (after trimming comments/semicolons)
    private static final Pattern SELECT_START = Pattern.compile("^\\s*\\(?\\s*SELECT\\b", Pattern.CASE_INSENSITIVE);

    // Naive multi-statement detection: two semicolons or a semicolon followed by non-whitespace + another statement
    private static final Pattern MULTI_STMT = Pattern.compile(".*;\\s*.+", Pattern.DOTALL);

    public static String sanitizeAndEnsureLimit(String sql) {
        if (sql == null) throw new IllegalArgumentException("SQL is empty");

        // Remove simple single-line comments starting with -- (not a full SQL parser)
        String withoutComments = sql.replaceAll("(?m)--.*?$", " ").trim();

        // Trim whitespace and trailing semicolons
        while (withoutComments.endsWith(";")) {
            withoutComments = withoutComments.substring(0, withoutComments.length() - 1).trim();
        }

        if (withoutComments.isEmpty()) {
            throw new IllegalArgumentException("SQL is empty after removing comments/semicolons.");
        }

        // Detect multi-statement attempts (naive)
        if (MULTI_STMT.matcher(sql).matches() || withoutComments.contains(";")) {
            throw new IllegalArgumentException("Multiple SQL statements are not allowed.");
        }

        // Uppercase for keyword checks
        String upper = withoutComments.toUpperCase();

        // Check forbidden keywords first so we can report which one
        for (String f : FORBIDDEN) {
            Pattern p = Pattern.compile("\\b" + Pattern.quote(f) + "\\b", Pattern.CASE_INSENSITIVE);
            if (p.matcher(upper).find()) {
                throw new IllegalArgumentException("Forbidden SQL keyword found: " + f);
            }
        }

        // Ensure it starts with SELECT
        if (!SELECT_START.matcher(withoutComments).find()) {
            throw new IllegalArgumentException("Only SELECT queries are allowed.");
        }

        // Ensure a LIMIT exists (naive check). If missing, append LIMIT 100
        Pattern limitPattern = Pattern.compile("\\bLIMIT\\b", Pattern.CASE_INSENSITIVE);
        String safe = withoutComments;
        if (!limitPattern.matcher(upper).find()) {
            safe = safe + " LIMIT 100";
        }

        return safe;
    }
}
