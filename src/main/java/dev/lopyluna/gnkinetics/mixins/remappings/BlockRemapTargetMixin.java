package dev.lopyluna.gnkinetics.mixins.remappings;

import dev.lopyluna.gnkinetics.content.utils.RemapTarget;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Block.class)
public abstract class BlockRemapTargetMixin implements RemapTarget.OfBlock {
    @Unique private Block gnkinetics$remapTarget;

    @Override
    public Block gnkinetics$getRemapTarget() {
        return gnkinetics$remapTarget;
    }

    @Override
    public void gnkinetics$setRemapTarget(Block target) {
        gnkinetics$remapTarget = target;
    }
}
