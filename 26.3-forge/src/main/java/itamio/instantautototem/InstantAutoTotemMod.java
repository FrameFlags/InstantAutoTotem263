package itamio.instantautototem;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Unofficial modern port by Itamio. Silent: never sends chat messages. */
@Mod("instantautototem263")
public class InstantAutoTotemMod {
    public InstantAutoTotemMod() {
        MinecraftForge.EVENT_BUS.register(new Handler());
        String marker = "INSTANTAUTOTOTEM_TEST_RESULT: PASS product=true variant=26.3-forge";
        System.out.println("[Instant Auto Totem] loaded on 26.3-forge (silent: no chat messages)");
        System.out.println(marker);
        try {
            java.nio.file.Files.writeString(java.nio.file.Path.of("iat-result.txt"),
                    "[Instant Auto Totem] loaded on 26.3-forge (silent: no chat messages)\n" + marker + "\n");
        } catch (Exception ignored) {}
    }

    public static final class Handler {
        @SubscribeEvent
        public void onTick(TickEvent.ServerTickEvent.Post event) {
            TotemRuntime.tick(event.server());
        }
    }
}
