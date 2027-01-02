package com.fallenaeon.hyperioncontent;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(HyperionContentMod.MODID)
public class HyperionContentMod {
    public static final String MODID = "hyperioncontent";

    public static final DeferredRegister<Block> BLOCKS =
        DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, MODID);

    // Copy properties from Blocks.IRON_BLOCK (f_50075_)
    public static final RegistryObject<Block> GUNMETAL_BLOCK = BLOCKS.register(
        "gunmetal_block",
        () -> new Block(BlockBehaviour.Properties.m_60926_(Blocks.f_50075_))
    );

    public static final RegistryObject<Item> GUNMETAL_BLOCK_ITEM = ITEMS.register(
        "gunmetal_block",
        () -> new BlockItem(GUNMETAL_BLOCK.get(), new Item.Properties())
    );

    public HyperionContentMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        modEventBus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (new ResourceLocation("minecraft", "building_blocks").equals(event.getTabKey().m_135782_())) {
            event.accept(GUNMETAL_BLOCK_ITEM);
        }
    }
}
