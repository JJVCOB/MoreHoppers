package net.jjvcob.morehoppers.hoppers;

/**
 * Behaviour settings shared by every hopper in this mod.
 *
 * <p>Each registered hopper block gets one tier (see {@link HopperTiers}).
 * The single {@link HopperBlockEntity} reads its tier from the block it
 * sits in, so a new hopper only needs a block registration plus a tier —
 * no new block or block-entity class.
 */
public record HopperTier(int moveItemSpeed, int movesPerTick, int randomSpeedRange) {

    /** A hopper with the given transfer cooldown and one move per tick. */
    public static HopperTier of(int moveItemSpeed) {
        return new HopperTier(moveItemSpeed, 1, 0);
    }

    /** A hopper with the given transfer cooldown and multiple moves per tick. */
    public static HopperTier of(int moveItemSpeed, int movesPerTick) {
        return new HopperTier(moveItemSpeed, movesPerTick, 0);
    }

    /** A hopper whose cooldown is randomized between {@code moveItemSpeed} and {@code moveItemSpeed + randomSpeedRange - 1}. */
    public static HopperTier random(int moveItemSpeed, int randomSpeedRange) {
        return new HopperTier(moveItemSpeed, 1, randomSpeedRange);
    }
}
