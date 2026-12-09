package dev.arcana.worldgen;

import java.util.List;
import dev.arcana.Arcana;
import dev.arcana.block.ModBlocks;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.BlockReplacement;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;


public class ModWorldgen {

    public static final ResourceKey<PlacedFeature> ARCANE_STONE_PLACED =
            ResourceKey.create(
                    Registries.PLACED_FEATURE,
                    Arcana.id("arcane_stone")
            );

    public static final ResourceKey<Feature> ARCANE_STONE_FEATURE =
            ResourceKey.create(
                    Registries.FEATURE,
                    Arcana.id("arcane_stone_ore")
            );

    public static void bootstrapFeatures(BootstrapContext<Feature> context) {

        RuleTest target = RuleTest.anyOf(
                new BlockMatchTest(Blocks.STONE),
                new BlockMatchTest(Blocks.DEEPSLATE)
        );

        BlockReplacement replacement = BlockReplacement.replace(
                target,
                ModBlocks.ARCANE_STONE.defaultBlockState()
        );

        OreFeature oreFeature = new OreFeature(
                List.of(replacement),
                6
        );

        context.register(ARCANE_STONE_FEATURE, oreFeature);
    }

    public static void bootstrapPlacedFeatures(
            BootstrapContext<PlacedFeature> context) {

        HolderGetter<Feature> features =
                context.lookup(Registries.FEATURE);

        Holder<Feature> ore =
                features.getOrThrow(ARCANE_STONE_FEATURE);

        List<PlacementModifier> modifiers = List.of(
                CountPlacement.of(4),
                InSquarePlacement.spread(),
                HeightRangePlacement.triangle(
                        VerticalAnchor.absolute(-32),
                        VerticalAnchor.absolute(48)
                ),
                BiomeFilter.biome()
        );

        PlacedFeature placedFeature = new PlacedFeature(
                ore,
                modifiers
        );

        context.register(ARCANE_STONE_PLACED, placedFeature);
    }

    public static void addFeatures() {
        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ARCANE_STONE_PLACED
        );
    }
}
