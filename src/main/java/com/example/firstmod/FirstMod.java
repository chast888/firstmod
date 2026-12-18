package com.example.firstmod;


import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FirstMod implements ModInitializer {

    public static final String MOD_ID = "firstmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final ResourceLocation Ruby_ID =
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "ruby");

    public static final Item Ruby = Registry.register(
            BuiltInRegistries.ITEM,
            Ruby_ID,
            new Item(new Item.Properties()));

    public static final ResourceLocation RUBY_BLOCK_ID =
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "ruby_block");

    public static final Block RUBY_BLOCK = Registry.register(
            BuiltInRegistries.BLOCK,
            RUBY_BLOCK_ID,
            new Block(BlockBehaviour.Properties.of())
    );

    public static final BlockItem RUBY_BLOCK_ITEM = Registry.register(
            BuiltInRegistries.ITEM,
            RUBY_BLOCK_ID,
            new BlockItem(RUBY_BLOCK, new Item.Properties())
    );

    @Override
    public void onInitialize() {
        LOGGER.info("FirstMod 加载成功！");
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).
                register(entries -> {
            entries.accept(Ruby);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS).
                register(entries -> {
                    entries.accept(RUBY_BLOCK);
                });
    }

}
