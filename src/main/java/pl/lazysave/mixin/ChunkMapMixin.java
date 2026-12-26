package pl.lazysave.mixin;

import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.lazysave.Tracker;

@Mixin(ChunkMap.class)
public class ChunkMapMixin {
    @Shadow @Final ServerLevel level;

    @Inject(method = "save(Lnet/minecraft/world/level/chunk/ChunkAccess;)Z", at = @At("HEAD"), cancellable = true)
    private void lazysave$skip(ChunkAccess chunk, CallbackInfoReturnable<Boolean> cir) {
        long pos = chunk.getPos().toLong();
        // Half-generated chunks are always saved: they hold parts of trees from neighbours.
        if (chunk instanceof LevelChunk
                && chunk.getInhabitedTime() == 0
                && chunk.getBlockEntitiesPos().isEmpty()
                && Tracker.isUntouched(level, pos)) {
            Tracker.skipped(level, pos);
            cir.setReturnValue(false);
            return;
        }
        Tracker.saving(level, pos);
    }
}
