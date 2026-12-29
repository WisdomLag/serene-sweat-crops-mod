package dev.wisdomlag.serenesweatcropsmod.mixin;

import dev.wisdomlag.serenesweatcropsmod.growth.CachedConditionHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import sereneseasons.season.SeasonalCropGrowthHandler;

@Mixin(SeasonalCropGrowthHandler.class)
public class SeasonalCropGrowthHandlerMixin {
    /**
     * Redirect SeasonalCropGrowthHandler.isGlassAboveBlock into isOutOfSeasonGrowthAllowed
     *
     * @param level   level
     * @param cropPos position of crop to check for
     * @return true if conditions for out of season growth are met
     */
    @Redirect(method = "onCropGrowth", at = @At(value = "INVOKE", target = "isGlassAboveBlock"), remap = false)
    private static boolean isOutOfSeasonGrowthAllowed(Level level, BlockPos cropPos) {
        return CachedConditionHelper.isOutOfSeasonGrowthAllowed(level, cropPos);
    }
}

/* todo: for testing, remove
/fill ~1 ~ ~1 ~36 ~ ~36 wheat[age=0] replace wheat
/fill ~1 ~ ~1 ~18 ~ ~18 wheat[age=0] replace wheat
/spark profiler --timeout 300
 */