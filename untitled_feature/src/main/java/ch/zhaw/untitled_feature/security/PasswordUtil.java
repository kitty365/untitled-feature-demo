package ch.zhaw.untitled_feature.security;

import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;

public class PasswordUtil {

    private static final Argon2PasswordEncoder encoder =
            Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8();

    public static boolean matches(String rawPassword, String hash) {
        if (hash == null) return false;

        // Kompatibilität: falls alte Hashes mit {argon2} gespeichert wurden
        if (hash.startsWith("{argon2}")) {
            hash = hash.substring("{argon2}".length());
        }
        return encoder.matches(rawPassword, hash);
    }

    public static String hash(String rawPassword) {
        // ab jetzt OHNE {argon2}
        return encoder.encode(rawPassword);
    }
}
