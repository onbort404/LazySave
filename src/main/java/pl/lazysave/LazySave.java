package pl.lazysave;

import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.EntityEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.level.ChunkEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;

@Mod("lazysave")
public class LazySave {
    public LazySave() {
        NeoForge.EVENT_BUS.addListener((ChunkEvent.Load e) -> {
            if (e.getLevel() instanceof ServerLevel level && e.isNewChunk()) {
                Tracker.generated(level, e.getChunk().getPos().toLong());
            }
        });
        NeoForge.EVENT_BUS.addListener((EntityJoinLevelEvent e) -> {
            if (e.getLevel() instanceof ServerLevel level && !(e.getEntity() instanceof Player)) {
                Tracker.entity(level, e.getEntity().chunkPosition().toLong());
            }
        });
        NeoForge.EVENT_BUS.addListener((EntityEvent.EnteringSection e) -> {
            if (e.getEntity().level() instanceof ServerLevel level && !(e.getEntity() instanceof Player)) {
                Tracker.entity(level, e.getNewPos().chunk().toLong());
            }
        });
        NeoForge.EVENT_BUS.addListener((RegisterCommandsEvent e) -> e.getDispatcher().register(
                Commands.literal("lazysave").executes(ctx -> {
                    ctx.getSource().sendSuccess(() -> Component.literal(
                            "LazySave: chunks left unsaved this session: " + Tracker.skippedCount()), false);
                    return 1;
                })));
        NeoForge.EVENT_BUS.addListener((ServerStoppedEvent e) -> Tracker.clear());
    }
}
