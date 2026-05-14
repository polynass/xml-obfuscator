import org.example.Obfuscator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ObfuscatorTest {

    @Test
    void testObfuscateAndRestore() {

        String original = "HELLO123";

        String obfuscated =
                Obfuscator.obfuscate(original);

        String restored =
                Obfuscator.unobfuscate(obfuscated);

        assertEquals(original, restored);
    }

    @Test
    void testDifferentStrings() {

        String original = "INDIA";

        String obfuscated =
                Obfuscator.obfuscate(original);

        assertNotEquals(original, obfuscated);
    }
}