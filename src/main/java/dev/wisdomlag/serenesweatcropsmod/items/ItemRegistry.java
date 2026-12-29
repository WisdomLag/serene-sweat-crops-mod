package dev.wisdomlag.serenesweatcropsmod.items;

import dev.wisdomlag.serenesweatcropsmod.SereneSweatCropsMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ItemRegistry {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, SereneSweatCropsMod.MODID);

    public static final RegistryObject<Item> ANALYZER = ITEMS.register(AnalyzerItem.ID, AnalyzerItem::new);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
