package me.scarletleaf1000.sunworks.block.custom.processor;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import me.scarletleaf1000.sunworks.block.custom.logistics.LaserRelayBlock;
import me.scarletleaf1000.sunworks.block.entity.custom.processor.LaserLensBlockEntity;
import me.scarletleaf1000.sunworks.block.entity.custom.processor.PedestalBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.EnumMap;
import java.util.Map;

public class LaserLensBlock extends BaseEntityBlock {
   public static final MapCodec<LaserLensBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
         propertiesCodec()
   ).apply(instance, LaserLensBlock::new));
   public static final DirectionProperty FACING = BlockStateProperties.FACING;
   public static final BooleanProperty DOUBLE = BooleanProperty.create("double");

   private static final Map<Direction, VoxelShape> SHAPES = new EnumMap<>(Map.of(
         Direction.UP,    Block.box(0, 0, 0, 16, 3, 16),     // plate on floor
         Direction.DOWN,  Block.box(0, 13, 0, 16, 16, 16),   // plate on ceiling
         Direction.NORTH, Block.box(0, 0, 13, 16, 16, 16),   // plate on south wall
         Direction.SOUTH, Block.box(0, 0, 0, 16, 16, 3),
         Direction.WEST,  Block.box(13, 0, 0, 16, 16, 16),
         Direction.EAST,  Block.box(0, 0, 0, 3, 16, 16)
   ));

   public LaserLensBlock(Properties properties) {
      super(properties);
   }

   @Override
   protected MapCodec<? extends BaseEntityBlock> codec() {
      return CODEC;
   }

   @Override
   public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
      return new LaserLensBlockEntity(blockPos, blockState);
   }

   @Override
   protected RenderShape getRenderShape(BlockState blockState) {
      return RenderShape.MODEL;
   }

   @Override
   protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
      return SHAPES.get(state.getValue(FACING));
   }

   @Override
   protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
      return SHAPES.get(state.getValue(FACING));
   }

   @Override
   protected void onRemove(BlockState blockState, Level level, BlockPos blockPos, BlockState newState, boolean movedByPiston) {
      if (blockState.getBlock() != newState.getBlock()) {
         if(level.getBlockEntity(blockPos) instanceof LaserLensBlockEntity blockEntity) {
            level.updateNeighbourForOutputSignal(blockPos, this);
         }
      }
      super.onRemove(blockState, level, blockPos, newState, movedByPiston);
   }
}
