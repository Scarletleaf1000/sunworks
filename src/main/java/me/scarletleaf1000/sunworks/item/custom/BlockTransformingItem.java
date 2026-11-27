package me.scarletleaf1000.sunworks.item.custom;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;
import java.util.Map;

public class BlockTransformingItem extends Item {
   private final Block base;
   private final Block transformed;
   private final Boolean consumed;
   private final Map<Property<?>, Comparable<?>> stateOverrides;

   public BlockTransformingItem(Block base, Block transformed, Properties properties, Boolean consumed) {
      this(base, transformed, properties, consumed, null);
   }

   public BlockTransformingItem(Block base, Block transformed, Properties properties, Boolean consumed,
                                @Nullable Map<Property<?>, Comparable<?>> stateOverrides) {
      super(properties);

      this.base = base;
      this.transformed = transformed;
      this.consumed = consumed;
      this.stateOverrides = stateOverrides;
   }

   public Block getBase() {
      return base;
   }

   public Block getTransformed() {
      return transformed;
   }

   public Boolean isConsumed() {
      return consumed;
   }

   @Override
   public InteractionResult onItemUseFirst(ItemStack stack, UseOnContext context) {
      BlockPos pos = context.getClickedPos();
      Block block = context.getLevel().getBlockState(pos).getBlock();
      if (block.equals(base)) {
         BlockState newState = applyStateOverrides(
               transformed.withPropertiesOf(context.getLevel().getBlockState(pos)));

         context.getLevel().setBlock(pos, newState, 3);
         if (consumed) {
            stack.shrink(1);
         }
         return InteractionResult.SUCCESS;
      }

      return InteractionResult.PASS;
   }

   private BlockState applyStateOverrides(BlockState state) {
      if (stateOverrides == null || stateOverrides.isEmpty()) {
         return state;
      }
      BlockState result = state;
      for (Map.Entry<Property<?>, Comparable<?>> entry : stateOverrides.entrySet()) {
         result = setProperty(result, entry.getKey(), entry.getValue());
      }
      return result;
   }

   @SuppressWarnings("unchecked")
   private static <T extends Comparable<T>> BlockState setProperty(
         BlockState state, Property<T> property, Comparable<?> value) {
      if (!state.hasProperty(property)) {
         return state;
      }
      return state.setValue(property, (T) value);
   }
}
