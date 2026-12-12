package dev.arcana.block;

import dev.arcana.Arcana;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {
    //Block registrations
    public static final ResourceKey<Block> ARCANE_STONE_KEY =
            ResourceKey.create(Registries.BLOCK, Arcana.id("arcane_stone"));

    public static final Block ARCANE_STONE = new Block(
            BlockBehaviour.Properties.of()
                    .setId(ARCANE_STONE_KEY)
                    .strength(3.0F, 3.0F)
                    .requiresCorrectToolForDrops()
    );

    public static final ResourceKey<Item> ARCANE_STONE_ITEM_KEY =
            ResourceKey.create(Registries.ITEM, Arcana.id("arcane_stone"));

    public static final BlockItem ARCANE_STONE_ITEM = new BlockItem(
            ARCANE_STONE,
            new Item.Properties().setId(ARCANE_STONE_ITEM_KEY)
    );


    public static final ResourceKey<Block> ARCANE_WORKBENCH_KEY =
            ResourceKey.create(Registries.BLOCK, Arcana.id("arcane_workbench"));

    public static final Block ARCANE_WORKBENCH = new ArcaneWorkbenchBlock(
            BlockBehaviour.Properties.of()
                    .setId(ARCANE_WORKBENCH_KEY)
    );

    public static final ResourceKey<Item> ARCANE_WORKBENCH_ITEM_KEY =
            ResourceKey.create(Registries.ITEM, Arcana.id("arcane_workbench"));

    public static final BlockItem ARCANE_WORKBENCH_ITEM = new BlockItem(
            ARCANE_WORKBENCH,
            new Item.Properties().setId(ARCANE_WORKBENCH_ITEM_KEY)
    );


    public static void initialize() {
        Registry.register(
                BuiltInRegistries.BLOCK,
                ARCANE_STONE_KEY,
                ARCANE_STONE);
        Registry.register(
                BuiltInRegistries.ITEM,
                ARCANE_STONE_ITEM_KEY,
                ARCANE_STONE_ITEM
        );


        Registry.register(
                BuiltInRegistries.BLOCK,
                ARCANE_WORKBENCH_KEY,
                ARCANE_WORKBENCH);
        Registry.register(
                BuiltInRegistries.ITEM,
                ARCANE_WORKBENCH_ITEM_KEY,
                ARCANE_WORKBENCH_ITEM
        );


        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS)
                .register(output -> output.accept(
                        new ItemStack(ARCANE_STONE_ITEM),
                        CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
                ));

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS)
                .register(output -> output.accept(
                        new ItemStack(ARCANE_WORKBENCH_ITEM),
                        CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
                ));
    }
}
