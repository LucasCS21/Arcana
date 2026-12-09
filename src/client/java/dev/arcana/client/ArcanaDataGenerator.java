package dev.arcana.client;

import dev.arcana.worldgen.ModWorldgen;
import dev.arcana.worldgen.ModWorldgenProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class ArcanaDataGenerator implements DataGeneratorEntrypoint {

	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

		pack.addProvider(ModWorldgenProvider::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(
				Registries.FEATURE,
				ModWorldgen::bootstrapFeatures
		);

		registryBuilder.add(
				Registries.PLACED_FEATURE,
				ModWorldgen::bootstrapPlacedFeatures
		);
	}
}
