import java.io.*;
import java.net.URISyntaxException;

class UserAuth {

    private static final String FILE = resolveFilePath();

    private static String resolveFilePath() {
        try {
            File codeDir = new File(UserAuth.class
                    .getProtectionDomain()
                    .getCodeSource()
                    .getLocation()
                    .toURI());
            File base = codeDir.isDirectory() ? codeDir : codeDir.getParentFile();
            return new File(base, "users.txt").getAbsolutePath();
        } catch (URISyntaxException e) {
            return "users.txt";
        }
    }

    public static void register(String username, String password,
                                String email, String mobile) throws Exception {
        username = username.trim();
        password = password.trim();
        email    = email.trim();
        mobile   = mobile.trim();
        if (username.contains(",") || password.contains(",")
                || email.contains(",") || mobile.contains(",")) {
            throw new IllegalArgumentException("Fields must not contain commas.");
        }

        ensureDataFile();

        if (fieldExists(0, username, true)) {
            throw new IllegalArgumentException("Username already taken.");
        }

        if (fieldExists(2, email, true)) {
            throw new IllegalArgumentException("Email is already registered.");
        }

        if (fieldExists(3, mobile, false)) {
            throw new IllegalArgumentException("Mobile number is already registered.");
        }

        try (FileWriter fw = new FileWriter(FILE, true)) {
            fw.write(username + "," + password + "," + email + "," + mobile + "\n");
        }
    }

    public static String login(String identity, String password) throws Exception {
        ensureDataFile();

        String id   = identity.trim();
        String pass = password.trim();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] data = line.split(",", -1);
                if (data.length < 4) continue;   // skip malformed rows

                String storedUser   = data[0].trim();
                String storedPass   = data[1].trim();
                String storedEmail  = data[2].trim();
                String storedMobile = data[3].trim();

                boolean identityMatches =
                        storedUser.equalsIgnoreCase(id)
                        || storedEmail.equalsIgnoreCase(id)
                        || storedMobile.equals(id);

                if (identityMatches && storedPass.equals(pass)) {
                    return storedUser;   // return real username on success
                }
            }
        }
        return null;   
    }

    private static boolean fieldExists(int colIndex, String value,
                                       boolean caseInsensitive) throws Exception {
        File file = new File(FILE);
        if (!file.exists()) return false;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] data = line.split(",", -1);
                if (data.length <= colIndex) continue;
                String stored = data[colIndex].trim();
                if (caseInsensitive
                        ? stored.equalsIgnoreCase(value)
                        : stored.equals(value)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String getUserByEmail(String email) throws Exception {
        ensureDataFile();

        String em = email.trim();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] data = line.split(",", -1);
                if (data.length < 4) continue;

                String storedUser   = data[0].trim();
                String storedEmail  = data[2].trim();

                if (storedEmail.equalsIgnoreCase(em)) {
                    return storedUser;   // return username for this email
                }
            }
        }
        return null;
    }

    public static void resetPassword(String email, String newPassword) throws Exception {
        String em = email.trim();
        String pass = newPassword.trim();

        if (em.contains(",") || pass.contains(",")) {
            throw new IllegalArgumentException("Fields must not contain commas.");
        }

        ensureDataFile();

        // Check if email exists
        String username = getUserByEmail(em);
        if (username == null) {
            throw new IllegalArgumentException("Email not found in the system.");
        }

        // Read all lines and update the matching one
        java.util.List<String> lines = new java.util.ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    lines.add("");
                    continue;
                }

                String[] data = trimmed.split(",", -1);
                if (data.length >= 4) {
                    String storedEmail = data[2].trim();
                    if (storedEmail.equalsIgnoreCase(em)) {
                        // Update this line with new password
                        lines.add(data[0] + "," + pass + "," + data[2] + "," + data[3]);
                    } else {
                        lines.add(trimmed);
                    }
                } else {
                    lines.add(trimmed);
                }
            }
        }

        // Write back all lines
        try (FileWriter fw = new FileWriter(FILE, false)) {
            for (String line : lines) {
                fw.write(line + "\n");
            }
        }
    }

    private static void ensureDataFile() throws Exception {
        File file = new File(FILE);
        if (!file.exists()) {
            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) parent.mkdirs();
            file.createNewFile();
        }
    }
}