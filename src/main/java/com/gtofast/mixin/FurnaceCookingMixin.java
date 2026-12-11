package com.gtofast.mixin;

import com.gtofast.config.GTOFastConfig;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = AbstractFurnaceBlockEntity.class, remap = false)
public abstract class FurnaceCookingMixin {
    @Inject(method = {"getTotalCookTime", "m_222692_"}, at = @At("RETURN"), cancellable = true, remap = false)
    private static void gtofast$scaleCookingTime(CallbackInfoReturnable<Integer> callback) {
        callback.setReturnValue(GTOFastConfig.scaleDuration(callback.getReturnValueI()));
    }
}
