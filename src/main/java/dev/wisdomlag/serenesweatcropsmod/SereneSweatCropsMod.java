package dev.wisdomlag.serenesweatcropsmod;

import com.mojang.logging.LogUtils;
import dev.wisdomlag.serenesweatcropsmod.items.ItemRegistry;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(SereneSweatCropsMod.MODID)
public class SereneSweatCropsMod {
    public static final String MODID = "serenesweatcropsmod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SereneSweatCropsMod(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();
        ItemRegistry.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ItemRegistry.ANALYZER);
        }
    }
}
