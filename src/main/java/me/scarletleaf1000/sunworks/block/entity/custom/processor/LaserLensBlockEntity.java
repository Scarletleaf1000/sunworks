package me.scarletleaf1000.sunworks.block.entity.custom.processor;

import me.scarletleaf1000.sunworks.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class LaserLensBlockEntity extends BlockEntity {
   public LaserLensBlockEntity(BlockPos pos, BlockState blockState) {
      super(ModBlockEntities.LASER_LENS_BE.get(), pos, blockState);
   }
}
