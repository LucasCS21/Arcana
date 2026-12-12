package dev.arcana.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class ArcaneWorkbenchBlockEntity extends BlockEntity {
    public ArcaneWorkbenchBlockEntity(
            BlockPos worldPosition,
            BlockState blockState
    ) {
        super(
                ModBlockEntities.ARCANE_WORKBENCH_BLOCK_ENTITY,
                worldPosition,
                blockState
        );
    }


}
