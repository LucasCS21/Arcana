package dev.arcana.block.entity;

import dev.arcana.Arcana;
import dev.arcana.block.ModBlocks;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Set;

public class ModBlockEntities {
    public static final ResourceKey<BlockEntityType<?>> ARCANE_WORKBENCH_BLOCK_ENTITY_KEY =
            ResourceKey.create(
                    Registries.BLOCK_ENTITY_TYPE,
                    Arcana.id("arcane_workbench")
            );

    public static final BlockEntityType<ArcaneWorkbenchBlockEntity> ARCANE_WORKBENCH_BLOCK_ENTITY =
            new BlockEntityType<>(
                    ArcaneWorkbenchBlockEntity::new,
                    Set.of(ModBlocks.ARCANE_WORKBENCH)
            );

    public static void initialize() {
        Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ARCANE_WORKBENCH_BLOCK_ENTITY_KEY,
                ARCANE_WORKBENCH_BLOCK_ENTITY
        );
    }
}
