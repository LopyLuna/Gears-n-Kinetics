package dev.lopyluna.gnkinetics.mixins.remappings;

import dev.lopyluna.gnkinetics.content.utils.RemapTarget;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Item.class)
public abstract class ItemRemapTargetMixin implements RemapTarget.OfItem {
    @Unique private Item gnkinetics$remapTarget;

    @Override
    public Item gnkinetics$getRemapTarget() {
        return gnkinetics$remapTarget;
    }

    @Override
    public void gnkinetics$setRemapTarget(Item target) {
        gnkinetics$remapTarget = target;
    }
}
