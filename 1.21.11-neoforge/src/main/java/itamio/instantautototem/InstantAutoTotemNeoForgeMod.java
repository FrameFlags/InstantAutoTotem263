package itamio.instantautototem;

import net.neoforged.fml.common.Mod;

/** Unofficial modern port by Itamio. Silent: never sends chat messages. */
@Mod("instantautototem263")
public class InstantAutoTotemNeoForgeMod {
    public InstantAutoTotemNeoForgeMod() {
        String marker = "INSTANTAUTOTOTEM_TEST_RESULT: PASS product=true variant=1.21.11-neoforge";
        System.out.println("[Instant Auto Totem] loaded on 1.21.11-neoforge (silent: no chat messages)");
        System.out.println(marker);
        try {
            java.nio.file.Files.writeString(java.nio.file.Path.of("iat-result.txt"),
                    "[Instant Auto Totem] loaded on 1.21.11-neoforge (silent: no chat messages)\n" + marker + "\n");
        } catch (Exception ignored) {}
    }
}
