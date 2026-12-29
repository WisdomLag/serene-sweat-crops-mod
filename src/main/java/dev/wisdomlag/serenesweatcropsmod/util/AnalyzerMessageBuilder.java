package dev.wisdomlag.serenesweatcropsmod.util;

import dev.wisdomlag.serenesweatcropsmod.growth.InsulationStatus;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public class AnalyzerMessageBuilder {
    public static MutableComponent buildMessage(
            boolean isInSeasonGrowth,
            boolean isSkyVisible,
            InsulationStatus insulation) {
        MutableComponent result = Component.empty();

        result.append(Component.translatableWithFallback("chat.serenesweatcropsmod.itsacrop", "???"));

        if (isInSeasonGrowth) {
            result.withStyle(ChatFormatting.GREEN);
        } else {
            result.withStyle(ChatFormatting.RED);
        }

        return result;
    }
}
