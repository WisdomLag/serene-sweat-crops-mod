package dev.wisdomlag.serenesweatcropsmod.growth;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

import java.util.HashMap;
import java.util.Map;

public class CachedConditionHelper {
    private record GrowthStatus(long lastCheckTickstamp, boolean isGrowthAllowed) {
    }

    static Map<ResourceKey<Level>, Map<BlockPos, GrowthStatus>> cache = new HashMap<>();
    static long lastCacheCleanupTickstamp = 0;

    // 20 ticks = 1 second
    final static long CACHE_STALE_TICKS = 5 * 20;

    static long counter = 0;

    public static boolean isOutOfSeasonGrowthAllowed(Level level, BlockPos cropPos) {
        final long nowTickstamp = level.getGameTime();
        cacheCleanup(nowTickstamp);

        Map<BlockPos, GrowthStatus> dimCache = cache.computeIfAbsent(
                level.dimension(),
                dimension -> new HashMap<>());

        GrowthStatus lastCachedEntry = dimCache.computeIfAbsent(
                cropPos,
                position -> new GrowthStatus(nowTickstamp, ConditionHelper.isOutOfSeasonGrowthAllowed(level, cropPos)));

        // cached value is still "fresh"
        if ((nowTickstamp - lastCachedEntry.lastCheckTickstamp) < CACHE_STALE_TICKS) {
            //SereneSweatCropsMod.LOGGER.info("return cached: {}", counter++);
            return lastCachedEntry.isGrowthAllowed;
        }

        // cached value is "stale", recalculate, update cache and return new value
        final boolean newStatus = ConditionHelper.isOutOfSeasonGrowthAllowed(level, cropPos);
        dimCache.put(cropPos, new GrowthStatus(nowTickstamp, newStatus));

        return newStatus;
    }

    private static void cacheCleanup(final long nowTickstamp) {
        lastCacheCleanupTickstamp = nowTickstamp;
//        Iterator<Map.Entry<ResourceKey<Level>, Map<BlockPos, GrowthStatus>>> outerIt =
//                cache.entrySet().iterator();
//
//        while (outerIt.hasNext()) {
//            Map<BlockPos, GrowthStatus> innerMap = outerIt.next().getValue();
//
//            Iterator<Map.Entry<BlockPos, GrowthStatus>> innerIt =
//                    innerMap.entrySet().iterator();
//
//            while (innerIt.hasNext()) {
//                Map.Entry<BlockPos, GrowthStatus> entry = innerIt.next();
//                if (entry.getValue().lastCheckTickstamp() < 20L) {
//                    innerIt.remove();
//                }
//            }
//
//            // Optional: remove empty inner maps
//            if (innerMap.isEmpty()) {
//                outerIt.remove();
//            }
//        }
    }
}
