package itamio.instantautototem;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** Quietly equips a totem into the offhand when the player is low on health. */
public final class TotemRuntime {
    private TotemRuntime() {}

    public static void tick(MinecraftServer server) {
        if (server == null) return;
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            if (player == null || !AutoTotemLogic.needsTotem(player.getHealth(), player.getMaxHealth())) continue;
            ItemStack offhand = player.getItemBySlot(EquipmentSlot.OFFHAND);
            if (!offhand.isEmpty() && offhand.is(Items.TOTEM_OF_UNDYING)) continue;
            for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
                ItemStack stack = player.getInventory().getItem(i);
                if (stack.isEmpty() || !stack.is(Items.TOTEM_OF_UNDYING)) continue;
                // removeItem mutates the inventory slot and returns the taken stack.
                ItemStack taken = player.getInventory().removeItem(i, 1);
                if (!taken.isEmpty()) {
                    player.setItemSlot(EquipmentSlot.OFFHAND, taken);
                    return;
                }
            }
        }
    }
}
