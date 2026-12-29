package net.jjvcob.morehoppers.hoppers;

import net.minecraft.world.level.block.Block;

import java.util.HashMap;
import java.util.Map;

/** Maps each registered hopper block to its {@link HopperTier}. */
public final class HopperTiers {

    private static final Map<Block, HopperTier> TIERS = new HashMap<>();

    /** Vanilla hopper behaviour, used when a block has no registered tier. */
    public static final HopperTier DEFAULT = HopperTier.of(8);

    private HopperTiers() {
    }

    public static void register(Block block, HopperTier tier) {
        TIERS.put(block, tier);
    }

    public static HopperTier get(Block block) {
        return TIERS.getOrDefault(block, DEFAULT);
    }
}
