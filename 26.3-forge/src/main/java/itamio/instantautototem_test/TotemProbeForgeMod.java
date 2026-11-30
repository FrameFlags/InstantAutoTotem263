package itamio.instantautototem_test;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod("instantautototem_test")
public final class TotemProbeForgeMod {
    private static int ticks;
    public TotemProbeForgeMod() { MinecraftForge.EVENT_BUS.register(this); }
    @SubscribeEvent
    public void onLogin(PlayerEvent.PlayerLoggedInEvent e) {
        TotemProbe.onJoin((net.minecraft.server.level.ServerPlayer) e.getEntity(), ticks);
    }
    @SubscribeEvent
    public void onTick(TickEvent.ServerTickEvent.Post e) { ticks++; TotemProbe.onTick(e.server(), ticks); }
}
