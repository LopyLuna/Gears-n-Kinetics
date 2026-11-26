package dev.lopyluna.gnkinetics.content.utils;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

/**
 * Duck interfaces implemented on {@link Block} and {@link Item} by mixins. They hold the remap target
 * directly on the object, so the hot-path lookups in {@link GearsRemapper} are a field read instead of a
 * HashMap lookup (getBlock()/getItem() are called millions of times per tick).
 */
public final class RemapTarget {
    private RemapTarget() {}

    public interface OfBlock {
        Block gnkinetics$getRemapTarget();

        void gnkinetics$setRemapTarget(Block target);
    }

    public interface OfItem {
        Item gnkinetics$getRemapTarget();

        void gnkinetics$setRemapTarget(Item target);
    }
}
