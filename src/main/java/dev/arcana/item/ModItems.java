package dev.arcana.item;

import dev.arcana.Arcana;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;

public class ModItems {
    // Item registrations

    public static final ResourceKey<Item> ARCANE_SHARD_KEY =
            ResourceKey.create(Registries.ITEM, Arcana.id("arcane_shard"));

    public static final Item ARCANE_SHARD = new ArcaneShardItem(
            new Item.Properties().setId(ARCANE_SHARD_KEY)
    );


    public static final ResourceKey<Item> ARCANE_CRYSTAL_KEY =
            ResourceKey.create(Registries.ITEM, Arcana.id("arcane_crystal"));

    public static final Item ARCANE_CRYSTAL = new ArcaneCrystalItem(
            new Item.Properties().setId(ARCANE_CRYSTAL_KEY)
    );


    public static final ResourceKey<Item> ARCANE_AMULET_KEY =
            ResourceKey.create(Registries.ITEM, Arcana.id("arcane_amulet"));

    public static final Item ARCANE_AMULET = new ArcaneAmuletItem(
            new Item.Properties().setId(ARCANE_AMULET_KEY)
    );


    public static void initialize() {
        Registry.register(BuiltInRegistries.ITEM, ARCANE_SHARD_KEY, ARCANE_SHARD);
        Registry.register(BuiltInRegistries.ITEM, ARCANE_CRYSTAL_KEY, ARCANE_CRYSTAL);
        Registry.register(BuiltInRegistries.ITEM, ARCANE_AMULET_KEY, ARCANE_AMULET);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register(output -> {
                    output.accept(
                            new ItemStack(ARCANE_SHARD),
                            CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
                    );

                    output.accept(
                            new ItemStack(ARCANE_CRYSTAL),
                            CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
                    );

                    output.accept(
                            new ItemStack(ARCANE_AMULET),
                            CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
                    );
                });
    }
}
