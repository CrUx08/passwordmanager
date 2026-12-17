
import model.VaultCrypto;

public class CryptoTest {

    public static void main(String[] args) throws Exception {

        String masterPassword = "MyMasterPassword123";
        String websitePassword = "GitHubSecret456";

        // Generate salt and IV
        String salt = VaultCrypto.generateSalt();
        String iv = VaultCrypto.generateIV();

        // Encrypt website password
        String encrypted = VaultCrypto.encrypt(
                websitePassword,
                masterPassword.toCharArray(),
                salt,
                iv
        );

        System.out.println("Original: " + websitePassword);
        System.out.println("Encrypted: " + encrypted);

        // Decrypt website password
        String decrypted = VaultCrypto.decrypt(
                encrypted,
                masterPassword.toCharArray(),
                salt,
                iv
        );

        System.out.println("Decrypted: " + decrypted);
        try {
    String wrongDecryption = VaultCrypto.decrypt(
            encrypted,
            "WrongMasterPassword".toCharArray(),
            salt,
            iv
    );

    System.out.println("Decrypted: " + wrongDecryption);

} catch (Exception e) {
    System.out.println("ACCESS DENIED: Incorrect master password.");
}
    }

}

