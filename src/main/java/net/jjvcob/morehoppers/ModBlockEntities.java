package net.jjvcob.morehoppers;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.jjvcob.morehoppers.hoppers.HopperBlockEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntities {

    /** One block-entity type for every hopper block; the tier (speed etc.) is chosen by the block. */
    public static final BlockEntityType<HopperBlockEntity> HOPPER = register("hopper", HopperBlockEntity::new,
            ModBlocks.END_HOPPER, ModBlocks.NETHERITE_HOPPER, ModBlocks.DIAMOND_HOPPER, ModBlocks.EMERALD_HOPPER,
            ModBlocks.GOLDEN_HOPPER, ModBlocks.COPPER_HOPPER, ModBlocks.BRICK_HOPPER, ModBlocks.STONE_HOPPER,
            ModBlocks.WOODEN_HOPPER, ModBlocks.DIRT_HOPPER);

    private static <T extends BlockEntity>BlockEntityType<T> register(
            String name,
            FabricBlockEntityTypeBuilder.Factory<? extends T> entityFactory,
            Block... blocks
    ) {
        Identifier id = Identifier.fromNamespaceAndPath(MoreHoppers.MOD_ID, name);
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id, FabricBlockEntityTypeBuilder.<T>create(entityFactory, blocks).build());
    }

    public static void initialize() {}
}
