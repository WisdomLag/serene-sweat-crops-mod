package dev.wisdomlag.serenesweatcropsmod.items;

import dev.wisdomlag.serenesweatcropsmod.growth.ConditionHelper;
import dev.wisdomlag.serenesweatcropsmod.growth.InsulationStatus;
import dev.wisdomlag.serenesweatcropsmod.util.AnalyzerMessageBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class AnalyzerItem extends Item {
    public static final String ID = "analyzer";

    public AnalyzerItem() {
        super(new Item.Properties());
    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (level.isClientSide()) {
            // no handling on client side
            return InteractionResult.SUCCESS;
        }

        Player player = context.getPlayer();
        if (player == null) {
            // activated by not a player, I guess...
            return InteractionResult.SUCCESS;
        }

        BlockPos clickedBlockPos = context.getClickedPos();
        BlockState clickedBlockState = level.getBlockState(clickedBlockPos);
        if (!clickedBlockState.is(BlockTags.CROPS)) {
            // not interesting block
            return InteractionResult.SUCCESS;
        }

        boolean isInSeasonGrowth = true;
        boolean isSkyVisible = true;
        InsulationStatus insulationStatus = InsulationStatus.OK;

        if (!ConditionHelper.isInSeasonGrowth(level, clickedBlockState, clickedBlockPos)) {
            isInSeasonGrowth = false;
            isSkyVisible = ConditionHelper.isSkyVisible(level, clickedBlockPos);
            //insulationStatus = ConditionHelper.
        }

        MutableComponent msg = AnalyzerMessageBuilder.buildMessage(isInSeasonGrowth, isSkyVisible, insulationStatus);
        player.displayClientMessage(msg, true);

        return InteractionResult.SUCCESS;
    }
}
