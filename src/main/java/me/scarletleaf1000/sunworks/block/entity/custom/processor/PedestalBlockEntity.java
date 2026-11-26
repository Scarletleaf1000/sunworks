package me.scarletleaf1000.sunworks.block.entity.custom.processor;

import me.scarletleaf1000.sunworks.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

public class PedestalBlockEntity extends BlockEntity {

   public PedestalBlockEntity(BlockPos pos, BlockState blockState) {
      super(ModBlockEntities.PEDESTAL_BE.get(), pos, blockState);
   }

   public final ItemStackHandler itemHandler = new ItemStackHandler(1) {
      @Override
      protected void onContentsChanged(int slot) {
         setChanged();
         if (level != null && !level.isClientSide) {
            level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
         }
      }
   };

   private float rotation;

   public void drops() {
      SimpleContainer inv = new SimpleContainer(itemHandler.getSlots());
      for(int i = 0; i < itemHandler.getSlots(); i++) {
         inv.setItem(i, itemHandler.getStackInSlot(i));
      }

      Containers.dropContents(this.level, this.worldPosition, inv);
   }

   @Nullable
   @Override
   public Packet<ClientGamePacketListener> getUpdatePacket() {
      return ClientboundBlockEntityDataPacket.create(this);
   }

   @Override
   public CompoundTag getUpdateTag(HolderLookup.Provider pRegistries) {
      return saveWithoutMetadata(pRegistries);
   }

   @Override
   public void onDataPacket(Connection net, ClientboundBlockEntityDataPacket pkt, HolderLookup.Provider pRegistries) {
      super.onDataPacket(net, pkt, pRegistries);
   }

   @Override
   protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
      tag.put("inventory", itemHandler.serializeNBT(registries));

      super.saveAdditional(tag, registries);
   }

   @Override
   protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
      itemHandler.deserializeNBT(registries, tag.getCompound("inventory"));

      super.loadAdditional(tag, registries);
   }

   public float getRenderingRotation() {
      rotation += 0.5f;
      if (rotation >= 360) {
         rotation = 0;
      }
      return rotation;
   }
}
