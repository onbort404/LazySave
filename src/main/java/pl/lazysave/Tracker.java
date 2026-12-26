package pl.lazysave;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/** Session-only memory of which chunks are safe to leave unsaved. */
public final class Tracker {
    /** Generated this session, never written by us, no block changes. */
    private static final Map<ResourceKey<Level>, Set<Long>> FRESH = new ConcurrentHashMap<>();
    /** Chunks that had any non-player entity: regenerating them could duplicate mobs. */
    private static final Map<ResourceKey<Level>, Set<Long>> WITH_ENTITIES = new ConcurrentHashMap<>();
    private static final Map<ResourceKey<Level>, Set<Long>> SKIPPED = new ConcurrentHashMap<>();

    private static Set<Long> of(Map<ResourceKey<Level>, Set<Long>> map, Level level) {
        return map.computeIfAbsent(level.dimension(), k -> ConcurrentHashMap.newKeySet());
    }

    public static void generated(Level level, long pos) { of(FRESH, level).add(pos); }
    public static void changed(Level level, long pos) { of(FRESH, level).remove(pos); }
    public static void entity(Level level, long pos) { of(WITH_ENTITIES, level).add(pos); }

    public static boolean isUntouched(Level level, long pos) {
        return of(FRESH, level).contains(pos) && !of(WITH_ENTITIES, level).contains(pos);
    }

    public static void skipped(Level level, long pos) { of(SKIPPED, level).add(pos); }

    /** The chunk is about to be written, so from now on it must always be saved. */
    public static void saving(Level level, long pos) {
        of(FRESH, level).remove(pos);
        of(SKIPPED, level).remove(pos);
    }

    public static int skippedCount() { return SKIPPED.values().stream().mapToInt(Set::size).sum(); }

    public static void clear() {
        FRESH.clear();
        WITH_ENTITIES.clear();
        SKIPPED.clear();
    }

    private Tracker() {}
}
