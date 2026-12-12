package dev.arcana.block;

import dev.arcana.block.entity.ArcaneWorkbenchBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class ArcaneWorkbenchBlock extends Block implements EntityBlock {

    public ArcaneWorkbenchBlock(Properties properties) {
        super(properties);
    }


    @Override
    public @Nullable BlockEntity newBlockEntity(
            @NonNull BlockPos worldPosition,
            @NonNull BlockState blockState
    ) {
        return new ArcaneWorkbenchBlockEntity(worldPosition, blockState);
    }
}