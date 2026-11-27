package me.scarletleaf1000.sunworks.block.entity;

import me.scarletleaf1000.sunworks.Sunworks;
import me.scarletleaf1000.sunworks.block.ModBlocks;
import me.scarletleaf1000.sunworks.block.entity.custom.generator.HelioreceiverBlockEntity;
import me.scarletleaf1000.sunworks.block.entity.custom.generator.ReflectionPanelBlockEntity;
import me.scarletleaf1000.sunworks.block.entity.custom.generator.SolarPanelBlockEntity;
import me.scarletleaf1000.sunworks.block.entity.custom.logistics.LaserRelayBlockEntity;
import me.scarletleaf1000.sunworks.block.entity.custom.processor.LaserLensBlockEntity;
import me.scarletleaf1000.sunworks.block.entity.custom.processor.PedestalBlockEntity;
import me.scarletleaf1000.sunworks.block.entity.custom.logistics.SunwellBlockEntity;
import me.scarletleaf1000.sunworks.block.entity.custom.multiblock.CoronaTapBlockEntity;
import me.scarletleaf1000.sunworks.block.entity.custom.multiblock.EnergyPortBlockEntity;
import me.scarletleaf1000.sunworks.block.entity.custom.processor.AlloySmelterBlockEntity;
import me.scarletleaf1000.sunworks.block.entity.custom.processor.SolarAlloySmelterBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, Sunworks.MOD_ID);

    public static final Supplier<BlockEntityType<AlloySmelterBlockEntity>> ALLOY_SMELTER_BE =
            BLOCK_ENTITIES.register("alloy_smelter_be", () -> BlockEntityType.Builder.of(
                    AlloySmelterBlockEntity::new, ModBlocks.ALLOY_SMELTER.get()).build(null));
    public static final Supplier<BlockEntityType<SolarAlloySmelterBlockEntity>> SOLAR_ALLOY_SMELTER_BE =
            BLOCK_ENTITIES.register("solar_alloy_smelter_be", () -> BlockEntityType.Builder.of(
                    SolarAlloySmelterBlockEntity::new, ModBlocks.SOLAR_ALLOY_SMELTER.get()).build(null));

    public static final Supplier<BlockEntityType<SolarPanelBlockEntity>> SOLAR_PANEL_BE =
            BLOCK_ENTITIES.register("solar_panel_be", () -> BlockEntityType.Builder.of(
                    SolarPanelBlockEntity::new, ModBlocks.SOLAR_PANEL.get()).build(null));

    public static final Supplier<BlockEntityType<ReflectionPanelBlockEntity>> REFLECTION_PANEL_BE =
            BLOCK_ENTITIES.register("reflection_panel_be", () -> BlockEntityType.Builder.of(
                    ReflectionPanelBlockEntity::new, ModBlocks.REFLECTION_PANEL.get()).build(null));

    public static final Supplier<BlockEntityType<HelioreceiverBlockEntity>> HELIORECEIVER_BE =
            BLOCK_ENTITIES.register("helioreceiver_be", () -> BlockEntityType.Builder.of(
                    HelioreceiverBlockEntity::new, ModBlocks.HELIORECEIVER.get()).build(null));

    public static final Supplier<BlockEntityType<EnergyPortBlockEntity>> ENERGY_PORT_BE =
            BLOCK_ENTITIES.register("energy_port_be", () -> BlockEntityType.Builder.of(
                    EnergyPortBlockEntity::new, ModBlocks.ENERGY_PORT.get()).build(null));

    public static final Supplier<BlockEntityType<CoronaTapBlockEntity>>  CORONA_TAP_BE  =
            BLOCK_ENTITIES.register("corona_tap_be", () -> BlockEntityType.Builder.of(
                    CoronaTapBlockEntity::new, ModBlocks.CORONA_TAP.get()).build(null));

    public static final Supplier<BlockEntityType<LaserRelayBlockEntity>> LASER_RELAY_BE =
            BLOCK_ENTITIES.register("simple_laser_relay_be", () -> BlockEntityType.Builder.<LaserRelayBlockEntity>of(
                    LaserRelayBlockEntity::new,
                    ModBlocks.SINGLE_LASER_RELAY.get(),
                    ModBlocks.DOUBLE_LASER_RELAY.get()
                    ).build(null)
            );

    public static final Supplier<BlockEntityType<SunwellBlockEntity>> SUNWELL_BE =
            BLOCK_ENTITIES.register("sunwell_be", () -> BlockEntityType.Builder.of(
                    SunwellBlockEntity::new, ModBlocks.SUNWELL.get()).build(null));

    public static final Supplier<BlockEntityType<PedestalBlockEntity>> PEDESTAL_BE =
            BLOCK_ENTITIES.register("pedestal_be", () -> BlockEntityType.Builder.of(
                    PedestalBlockEntity::new, ModBlocks.PEDESTAL.get()).build(null));

    public static final Supplier<BlockEntityType<LaserLensBlockEntity>> LASER_LENS_BE =
          BLOCK_ENTITIES.register("laser_lens_be", () -> BlockEntityType.Builder.of(
                LaserLensBlockEntity::new, ModBlocks.LASER_LENS.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
