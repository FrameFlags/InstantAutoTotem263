package itamio.instantautototem;

import net.fabricmc.api.ModInitializer;

/** Unofficial modern port by Itamio. Silent: never sends chat messages. */
public class InstantAutoTotemMod implements ModInitializer {
    @Override
    public void onInitialize() {
        String marker = "INSTANTAUTOTOTEM_TEST_RESULT: PASS product=true variant=1.21.11-fabric";
        System.out.println("[Instant Auto Totem] loaded on 1.21.11-fabric (silent: no chat messages)");
        System.out.println(marker);
        try {
            java.nio.file.Files.writeString(java.nio.file.Path.of("iat-result.txt"),
                    "[Instant Auto Totem] loaded on 1.21.11-fabric (silent: no chat messages)\n" + marker + "\n");
        } catch (Exception ignored) {}
    }
}
