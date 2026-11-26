package me.scarletleaf1000.sunworks.block.custom.processor;

import com.mojang.serialization.MapCodec;
import me.scarletleaf1000.sunworks.block.entity.custom.processor.PedestalBlockEntity;
import me.scarletleaf1000.sunworks.block.entity.custom.processor.SolarAlloySmelterBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class PedestalBlock extends BaseEntityBlock {
   public static final MapCodec<PedestalBlock> CODEC = simpleCodec(PedestalBlock::new);

   public PedestalBlock(Properties properties) {
      super(properties);
   }

   @Override
   protected MapCodec<? extends BaseEntityBlock> codec() {
      return CODEC;
   }

   @Override
   protected RenderShape getRenderShape(BlockState blockState) {
      return RenderShape.MODEL;
   }

   @Override
   public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
      return new PedestalBlockEntity(blockPos, blockState);
   }

   @Override
   protected void onRemove(BlockState blockState, Level level, BlockPos blockPos, BlockState newState, boolean movedByPiston) {
      if (blockState.getBlock() != newState.getBlock()) {
         if(level.getBlockEntity(blockPos) instanceof PedestalBlockEntity blockEntity) {
            blockEntity.drops();
            level.updateNeighbourForOutputSignal(blockPos, this);
         }
      }
      super.onRemove(blockState, level, blockPos, newState, movedByPiston);
   }

   @Override
   protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                             Player player, InteractionHand hand, BlockHitResult hitResult) {
      if (level.getBlockEntity(pos) instanceof PedestalBlockEntity blockEntity) {
         if (blockEntity.itemHandler.getStackInSlot(0).isEmpty() && !stack.isEmpty()) {
            blockEntity.itemHandler.setStackInSlot(0, stack.copyWithCount(1));
            stack.setCount(stack.getCount() - 1);
            level.playLocalSound(player, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.5f, 1f);
         } else {
            ItemStack pedestalStack = blockEntity.itemHandler.getStackInSlot(0);
            if (stack.isEmpty()) {
               player.setItemInHand(hand, pedestalStack);
               blockEntity.itemHandler.setStackInSlot(0, ItemStack.EMPTY);
               level.playLocalSound(player, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.5f, 1f);
            } else if (stack.getCount() == 1) {
               blockEntity.itemHandler.setStackInSlot(0, stack.copyWithCount(1));
               stack.setCount(stack.getCount() - 1);
               player.setItemInHand(hand, pedestalStack);
               level.playLocalSound(player, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.5f, 1f);
            }
         }
      }

      return ItemInteractionResult.SUCCESS;
   }
}
