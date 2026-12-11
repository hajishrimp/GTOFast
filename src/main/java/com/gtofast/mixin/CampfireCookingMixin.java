package com.gtofast.mixin;

import com.gtofast.config.GTOFastConfig;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = CampfireBlockEntity.class, remap = false)
public abstract class CampfireCookingMixin {
    @ModifyVariable(method = {"placeFood", "m_238284_"}, at = @At("HEAD"), argsOnly = true, ordinal = 0, remap = false)
    private int gtofast$scaleCookingTime(int duration) {
        return GTOFastConfig.scaleDuration(duration);
    }
}
